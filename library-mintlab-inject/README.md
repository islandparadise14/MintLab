# library-mintlab-inject

kotlin-inject 기반 KMP 의존성 주입 라이브러리.

---

## Gradle 설정

### settings.gradle.kts

```kotlin
pluginManagement {
    includeBuild("path/to/library-mintlab-inject/gradle-plugin")
}
```

### 라이브러리 모듈

```kotlin
// build.gradle.kts
plugins {
    id("mintlab.inject")
}
```

### 앱 모듈

멀티 모듈이 아니면 앱 모듈에 `mintlab.inject.app` 하나만 붙이면 된다.

```kotlin
// build.gradle.kts
plugins {
    id("mintlab.inject.app")
}
```

Web/iOS 앱이 의존하는 라이브러리 모듈에는 jvm 타깃이 포함되어 있어야 한다.

---

## 주입

### 생성자 주입

`@Inject`를 붙이면 그 클래스의 생성자 파라미터는 DI 그래프에서 자동으로 주입된다.

```kotlin
@Inject
class UserService(
    private val repo: UserRepository,
)
```

### 인터페이스 바인딩

구현체를 인터페이스에 바인딩할 때는 `@Module`로 선언한다.

```kotlin
@Module
interface HomeModule {
    @Provides fun bindUserRepository(impl: UserRepositoryImpl): UserRepository = impl
}
```

### 컴포넌트에서 직접 접근

`@Provides` / `@IntoSet` / `@IntoMap`이 붙은 바인딩은 AppComponent에 accessor property가 자동 생성된다.

```kotlin
@Module
interface AppModule {
    @Provides fun bindUserService(impl: UserServiceImpl): UserService = impl

    @Provides @IntoSet
    fun provideController(service: UserService): Controller = UserController(service)
}

// 자동 생성되는 AppComponent:
// abstract val userService: UserService
// abstract val controllers: Set<Controller>

val component = AppComponent.create()
component.userService.doSomething()
component.controllers.forEach { it.register() }
```

### ViewModel (Compose)

ViewModel은 `@InjectViewModel`을 추가로 붙인다. 생성자 파라미터는 동일하게 주입된다.

```kotlin
@InjectViewModel
class HomeViewModel(
    private val service: UserService,
) : ViewModel()
```

Composable에서는 `injectViewModel()`로 가져온다.

```kotlin
@Composable
fun HomeScreen() {
    val vm: HomeViewModel = injectViewModel()
}
```

## 앱 초기화

`AppComponent`는 자동 생성된다. iOS 앱에서는 `AppComponent::class.create()` 대신 `createAppComponent()`를 사용한다.


```kotlin
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val component = remember { AppComponent.create() }
    CompositionLocalProvider(
        LocalViewModelFactories provides component.viewModelFactories,
    ) {
        content()
    }
}
```

## ViewModel 스코핑

`injectViewModel()`은 `LocalViewModelStoreOwner`를 자동으로 사용한다.
화면 단위 스코핑이 필요하면 Voyager, Decompose 같은 Navigation 라이브러리를 사용한다.
