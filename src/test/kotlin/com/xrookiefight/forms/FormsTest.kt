package com.xrookiefight.forms

import com.xrookiefight.forms.elements.ImageType

class FormsTest {

    fun simpleForm() : SimpleForm {
        return SimpleForm("Title section", "Content section")
            .title("You can also use this function for title")
            .content("And this function for content")
            .button("Button with no image")
            .button("Button with path image", ImageType.PATH, "textures/icons/diamond")
            .button("Button with url image", ImageType.URL, "https://google.com")
    }

    fun modalForm() : ModalForm {
        return ModalForm("Title section", "Content section")
            .title("You can also use this function for title")
            .content("And this function for content")
            .yesText("Yes button")
            .noText("No button")
    }

    fun customForm() : CustomForm {
        return CustomForm("Title section")
            .title("You can also use this function for title")
            .label("Label section")
            .input("Input section", "Placeholder goes here", "Some default text")
            .toggle("Toggle section", false)
            .dropdown("Dropdown section", listOf("Sup world", "Hi world"), 0)
            .slider("Slider section", 1, 5, 1)
            .addStepSlider("Step slider section", listOf("Step1", "Step2"), 1)
    }
}
