package com.xrookiefight.forms

import cn.nukkit.Player
import cn.nukkit.form.element.ElementButton
import cn.nukkit.form.element.ElementButtonImageData
import cn.nukkit.form.window.FormWindowSimple
import com.xrookiefight.forms.elements.ImageType
import com.xrookiefight.forms.response.SimpleFormResponse

class SimpleForm(title: String = "", content: String = "") : Form()
{

    init { form = FormWindowSimple(title, content) }

    fun send(player: Player, response: SimpleFormResponse) {
        playersForm.put(player.name, response)
        player.showFormWindow(form)
    }

    fun send(player: Player, block: (player: Player, data: Int?) -> Unit) {
        send(player, object : SimpleFormResponse {
            override fun handle(player: Player, data: Int?) {
                block(player, data)
            }
        })
    }

    fun setTitle(value: String): SimpleForm {
        (form as FormWindowSimple).title = value
        return this
    }

    fun setContent(value: String): SimpleForm {
        (form as FormWindowSimple).content = value
        return this
    }

    fun title(value: String): SimpleForm = setTitle(value)
    fun content(value: String): SimpleForm = setContent(value)

    fun addButton(text: String): SimpleForm {
        (form as FormWindowSimple).addButton(ElementButton(text))
        return this
    }

    fun addButton(text: String, type: ImageType, icon: String): SimpleForm {
        val button = ElementButton(text)
        val imageType = when(type){
            ImageType.PATH -> "path"
            ImageType.URL -> "url"
        }
        button.addImage(ElementButtonImageData(imageType, icon))
        (form as FormWindowSimple).addButton(button)
        return this
    }

    fun button(text: String) : SimpleForm = addButton(text)
    fun button(text: String, type: ImageType, icon: String) : SimpleForm = addButton(text, type, icon)

}