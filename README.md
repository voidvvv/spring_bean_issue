## spring bean initialize issue
in this project, there is a beanPostProcessor to modify bean object, and an AOP to enchance the target service object bean, at the same time ,there is a circular reference between ``TestA`` and ``TestB``.
``TestController`` depend on ``TestA`` and ``TestB``.

### exception:
When starting the application while the  ``TestController`` whith Lazy annotation, the application could be started up successfully, now we request http://localhost:8080/test/show , we will get an error, the testB in TestA is Null, TestA in TestB is null either.
we got two different representation for bean autowire:
1. for Lazy bean, we can get other illegal bean (``TestController`` could get TestA and TestB)
2. for other bean, we could not autowire illegal bean (``TestA`` could not get ``TestB``, vice versa), but the application still start up success, this is not make sense.

### expectation
there should be an error at starting process when we got illegal bean.


### analysis
when detect circular reference in first round (initial ``TestA``, find circular reference between ``TestA`` & ``TestB``), this check will find the dependent between TestA and TestB, and then throw an exception to abandon the Bean initialization.
![img.png](img.png)

but at the next round (initial ``TestB``, find circular reference between ``TestA`` & ``TestB``), this check could not find the dependent between TestA and TestB, then the application start up successfully with illegal bean.

the root cause of this issue should be class ``org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor.AutowiredFieldElement#inject``, when spring find the illegal bean in first round (initial ``TestA``, find circular reference between ``TestA`` & ``TestB``),  in the ``org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor.AutowiredFieldElement.resolveFieldValue``, the dependent mapping between these two beans was build, and then the cached flag in ``AutowiredFieldElement`` was set to true
![img_1.png](img_1.png)
during abandon process, the dependent mapping was clear. but the cached flag in ``AutowiredFieldElement`` was not reset to false, 
so at the next round (initial ``TestB``, find circular reference between ``TestA`` & ``TestB``), the dependent mapping between these two beans was not build again, the check logic think there is no dependent between TestA and TestB,
![img_2.png](img_2.png)
then the application start up successfully with illegal bean.




