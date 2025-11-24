# Software Engineering – TP04 Spring Frameworks Report

## 1. Environment

- **Framework**: Spring Boot (Spring MVC)
- **Language**: Java
- **Build tool**: Gradle
- **Base URL**: `http://localhost:8080/TP04`

---

## TP04.1. Task 1

**Requirement**

> Write an endpoint that will serve path  
> `http://localhost:8080/TP04/task1`  
> It will display heading 1 with content “Welcome to TP04 Task1”.

**Implementation**

- **Controller**

  ```java
  @Controller
  @RequestMapping("/TP04")
  public class ProductController {

      // Task 1: http://localhost:8080/TP04/task1
      @GetMapping("/task1")
      public String task1() {
          return "task1";
      }
  }
  ```
- **View file**
> File: src/main/resources/templates/task1.html
```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TP04 - Task 1</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4">
    <h1>Welcome to TP04 Task1</h1>
</body>
</html>
```
**How to test**
- Open: http://localhost:8080/TP04/task1
- Expected: Page with <h1>Welcome to TP04 Task1</h1>.

---

## TP04.2. Task 2

**Requirement**

> Write an endpoint that will serve path  
> `http://localhost:8080/TP04/task2`  
> It will display a login form with username and password fields.

**Implementation**

- **Controller**

  ```java
  @Controller
  @RequestMapping("/TP04")
  public class ProductController {

      // Task 2: http://localhost:8080/TP04/task2
      @GetMapping("/task2")
      public String task2() {
          return "task2";
      }
  }
  ```
- **View file**
> File: src/main/resources/templates/task2.html
```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TP04 - Task 2</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex align-items-center justify-content-center vh-100">
    <div class="card p-4" style="min-width: 320px; max-width: 400px;">
        <h2 class="mb-3">Sign in</h2>
        <form action="/TP04/login" method="post">
            <div class="mb-3">
                <label for="username" class="form-label">Username</label>
                <input type="text" class="form-control" id="username" name="username" required>
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" class="form-control" id="password" name="password" required>
            </div>
            <div class="mb-3 text-danger" th:if="${error}" th:text="${error}"></div>
            <button type="submit" class="btn btn-primary w-100">Sign in</button>
        </form>
    </div>
</body>
</html>
```
**How to test**
- Open: http://localhost:8080/TP04/task2
- Expected: Page with login form.
![alt text](image.png)

---

## TP04.3. Task 3

**Requirement**

> Write an endpoint that will serve path  
> `http://localhost:8080/TP04/task3`  
> It will display a signup form with username, email, password, and confirm password fields.

**Implementation**

- **Controller**

  ```java
  @Controller
  @RequestMapping("/TP04")
  public class ProductController {

      // Task 3: http://localhost:8080/TP04/task3
      @GetMapping("/task3")
      public String task3() {
          return "task3";
      }
  }
  ```
- **View file**
> File: src/main/resources/templates/task3.html
```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TP04 - Task 3</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex align-items-center justify-content-center vh-100">
    <div class="card p-4" style="min-width: 320px; max-width: 400px;">
        <h2 class="mb-3">Sign up</h2>
        <form action="/TP04/signup" method="post">
            <div class="mb-3">
                <label for="username" class="form-label">Username</label>
                <input type="text" class="form-control" id="username" name="username" required>
            </div>
            <div class="mb-3">
                <label for="email" class="form-label">Email Address</label>
                <input type="email" class="form-control" id="email" name="email" required>
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" class="form-control" id="password" name="password" required>
            </div>
            <div class="mb-3">
                <label for="confirm_password" class="form-label">Confirm Password</label>
                <input type="password" class="form-control" id="confirm_password" name="confirm_password" required>
            </div>
            <div class="mb-3 text-danger" th:if="${error}" th:text="${error}"></div>
            <button type="submit" class="btn btn-primary w-100">Sign up</button>
        </form>
    </div>
</body>
</html>
```
**How to test**
- Open: http://localhost:8080/TP04/task3
- Expected: Page with signup form.
![alt text](image-1.png)

---

## TP04.4. Task 4

**Requirement**

> Write an endpoint that will serve path  
> `http://localhost:8080/TP04/task4`  
> It will display a list of updates.

**Implementation**

- **Controller**

  ```java
  @Controller
  @RequestMapping("/TP04")
  public class ProductController {

      // Task 4: http://localhost:8080/TP04/task4
      @GetMapping("/task4")
      public String task4() {
          return "task4";
      }
  }
  ```
- **View file**
> File: src/main/resources/templates/task4.html
```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TP04 - Task 4</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4">
    <h2>Recent updates</h2>
    <div class="mb-3">
        <h6>@username</h6>
        <p>Donec id elit non mi porta gravida at eget metus. Fusce dapibus, tellus ac cursus commodo.</p>
    </div>
    <div class="mb-3">
        <h6>@username</h6>
        <p>Donec id elit non mi porta gravida at eget metus. Fusce dapibus, tellus ac cursus commodo.</p>
    </div>
    <div class="mb-1">
        <h6>@username</h6>
        <p>Donec id elit non mi porta gravida at eget metus. Fusce dapibus, tellus ac cursus commodo.</p>
    </div>
    <a href="#">All updates</a>
</body>
</html>
```
**How to test**
- Open: http://localhost:8080/TP04/task4
- Expected: Page with list of updates.
![alt text](image-2.png)

---

## TP04.5. Task 5

**Requirement**

> Write an endpoint that will serve path  
> `http://localhost:8080/TP04/task5`  
> It will display a dashboard.

**Implementation**

- **Controller**

  ```java
  @Controller
  @RequestMapping("/TP04")
  public class ProductController {

      // Task 5: http://localhost:8080/TP04/task5
      @GetMapping("/task5")
      public String task5() {
          return "task5";
      }
  }
  ```
- **View file**
> File: src/main/resources/templates/task5.html
```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TP04 - Task 5</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4">
    <h2>Dashboard</h2>
    <div class="mb-3">
        <h6>@username</h6>
        <p>Donec id elit non mi porta gravida at eget metus. Fusce dapibus, tellus ac cursus commodo.</p>
    </div>
    <div class="mb-3">
        <h6>@username</h6>
        <p>Donec id elit non mi porta gravida at eget metus. Fusce dapibus, tellus ac cursus commodo.</p>
    </div>
    <div class="mb-1">
        <h6>@username</h6>
        <p>Donec id elit non mi porta gravida at eget metus. Fusce dapibus, tellus ac cursus commodo.</p>
    </div>
    <a href="#">All updates</a>
</body>
</html>
```
**How to test**
- Open: http://localhost:8080/TP04/task5
- Expected: Page with dashboard.
![alt text](image-3.png)

---
