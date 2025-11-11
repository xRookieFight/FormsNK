package com.xrookiefight.forms

import cn.nukkit.Player
import cn.nukkit.form.window.FormWindowModal
import com.xrookiefight.forms.response.ModalFormResponse

class ModalForm(title: String = "", content: String = "", yesText: String = "", noText: String = "") : Form() {

    init {
        form = FormWindowModal(title, content, yesText, noText)
    }

    fun send(player: Player, response: ModalFormResponse) {
        playersForm.put(player.name, response)
        player.showFormWindow(form)
    }

    fun send(player: Player, block: (player: Player, data: Boolean?) -> Unit) {
        send(player, object : ModalFormResponse {
            override fun handle(player: Player, data: Boolean?) {
                block(player, data)
            }
        })
    }

    fun setTitle(value: String): ModalForm {
        (form as FormWindowModal).title = value
        return this
    }

    fun setContent(value: String): ModalForm {
        (form as FormWindowModal).content = value
        return this
    }

    fun title(value: String): ModalForm = setTitle(value)
    fun content(value: String): ModalForm = setContent(value)

    fun yesText(text: String): ModalForm {
        (form as FormWindowModal).button1 = text
        return this
    }

    fun noText(text: String): ModalForm {
        (form as FormWindowModal).button2 = text
        return this
    }

    fun yes(text: String): ModalForm = yesText(text)
    fun no(text: String): ModalForm = noText(text)
}