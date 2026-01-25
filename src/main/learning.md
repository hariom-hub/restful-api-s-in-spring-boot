# Understanding and creating web server using spring boot.

![img.png](img.png)

## HttpMessageConvertor (jackson -> json)
helps sping-boot in converting dto(data transition object) to json

![img_1.png](img_1.png)

### @Data : annotation in lombook.data that helps to generate boilerplate code for constructor's getter(), setter, toString(), hashcode()
### @AllArgsConstructor : automatically creates parameterized constructor in controller
### ModelMapper(https://modelmapper.org)

## service layer - entities -> dto 

## response entity - ResponseEntity(status().body().header()) 
### ResponseEntity helps developers to define http status of response like 200 for ok, 404 not found etc.
### put - major changes in entity
### patch - partial changes in entity
