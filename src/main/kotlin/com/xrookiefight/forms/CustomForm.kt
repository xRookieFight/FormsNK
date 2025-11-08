package com.xrookiefight.forms

import cn.nukkit.Player
import cn.nukkit.form.element.ElementDropdown
import cn.nukkit.form.element.ElementInput
import cn.nukkit.form.element.ElementLabel
import cn.nukkit.form.element.ElementSlider
import cn.nukkit.form.element.ElementStepSlider
import cn.nukkit.form.element.ElementToggle
import cn.nukkit.form.window.FormWindowCustom
import com.xrookiefight.forms.response.CustomFormResponse

class CustomForm(title: String = "") : Form() {

    init {
        form = FormWindowCustom(title)
    }

    fun send(player: Player, response: CustomFormResponse) {
        playersForm.put(player.name, response)
        player.showFormWindow(form)
    }

    fun send(player: Player, block: (player: Player, data: List<Any>?) -> Unit) {
        send(player, object : CustomFormResponse {
            override fun handle(targetPlayer: Player, data: List<Any>?) {
                block(targetPlayer, data)
            }
        })
    }

    fun setTitle(value: String): CustomForm {
        (form as FormWindowCustom).title = value
        return this
    }

    fun title(value: String): CustomForm = setTitle(value)

    fun addLabel(value: String): CustomForm {
        (form as FormWindowCustom).addElement(ElementLabel(value))
        return this
    }

    fun label(value: String): CustomForm = addLabel(value)

    fun addInput(name: String = "", placeholder: String = "", defaultText: String = ""): CustomForm {
        val element = ElementInput(name, placeholder, defaultText)
        (form as FormWindowCustom).addElement(element)
        return this
    }

    fun input(name: String = "", placeholder: String = "", defaultText: String = ""): CustomForm = addInput(name, placeholder, defaultText)

    fun addToggle(name: String = "", defaultValue: Boolean = false): CustomForm {
        val element = ElementToggle(name, defaultValue)
        (form as FormWindowCustom).addElement(element)
        return this
    }

    fun toggle(name: String = "", defaultValue: Boolean = false): CustomForm = addToggle(name, defaultValue)

    fun addDropDown(name: String, list: List<String>, defaultValue: Int = 0): CustomForm {
        val element = ElementDropdown(name, list, defaultValue)
        (form as FormWindowCustom).addElement(element)
        return this
    }

    fun dropdown(name: String, list: List<String>, defaultValue: Int = 0): CustomForm = addDropDown(name, list, defaultValue)

    fun addSlider(name: String, min: Int, max: Int, step: Int = 1, defaultValue: Int = 0): CustomForm {
        val element = ElementSlider(name, min.toFloat(), max.toFloat(), step, defaultValue.toFloat())
        (form as FormWindowCustom).addElement(element)
        return this
    }

    fun slider(name: String, min: Int, max: Int, step: Int = 1, defaultValue: Int = 0): CustomForm = addSlider(name, min, max, step, defaultValue)

    fun addStepSlider(name: String, list: List<String>, defaultStep: Int = 0): CustomForm {
        val element = ElementStepSlider(name, list, defaultStep)
        (form as FormWindowCustom).addElement(element)
        return this
    }

    fun stepSlider(name: String, list: List<String>, defaultStep: Int = 0): CustomForm = addStepSlider(name, list, defaultStep)
}