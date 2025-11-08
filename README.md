# FormsNK

Simple, lightweight form library for Nukkit

> [!IMPORTANT]
> This project is a Kotlin port and **further developed version** of [FormAPI](https://github.com/ScarletRedMan/FormAPI).  
> We welcome contributions and issues.


## Examples:
### SimpleForm:
```kotlin
val form = SimpleForm("Test simple form")
    .content("Sample text")
    .button("Just a button")
    .button("Button with diamond", ImageType.PATH, "textures/items/diamond")

form.send(player) { targetPlayer, data ->
    if(data == null) return@send

    targetPlayer.sendMessage(data.toString())
}
```

---

### ModalForm:
```kotlin
val form = ModalForm("Test modal form")
    .content("Sample text")
    .yesText("Yes")
    .noText("No")

form.send(player) { targetPlayer, data ->
    if(data == null) return@send

    targetPlayer.sendMessage(data.toString())
}
```

---

### CustomForm:
```kotlin
val form = ModalForm("Test custom form")
    .content("Sample text")
    .label("Sup world")
    .input("Some input", "Placeholder", "Default")

form.send(player) { targetPlayer, data ->
    if(data == null) return@send

    targetPlayer.sendMessage(data.toString())
}
```

## License:
[LICENSE](./LICENSE)
