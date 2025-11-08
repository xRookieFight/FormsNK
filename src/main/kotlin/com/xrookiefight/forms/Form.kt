package com.xrookiefight.forms

import cn.nukkit.Player
import cn.nukkit.form.window.FormWindow
import com.xrookiefight.forms.response.CustomFormResponse
import com.xrookiefight.forms.response.FormResponse
import com.xrookiefight.forms.response.ModalFormResponse
import com.xrookiefight.forms.response.SimpleFormResponse
import java.util.HashMap

abstract class Form {
    companion object {
        var playersForm: HashMap<String, FormResponse> = HashMap<String, FormResponse>()
    }

    protected var form: FormWindow? = null

    fun send(player: Player) =
        player.showFormWindow(form)

    fun sendForm(player: Player, form: FormWindow, response: ModalFormResponse) {
        playersForm.put(player.name, response)
        player.showFormWindow(form)
    }

    fun sendForm(player: Player, form: FormWindow, response: CustomFormResponse) {
        playersForm.put(player.name, response)
        player.showFormWindow(form)
    }

    fun sendForm(player: Player, form: FormWindow, response: SimpleFormResponse) {
        playersForm.put(player.name, response)
        player.showFormWindow(form)
    }
}
