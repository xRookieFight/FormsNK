package com.xrookiefight.forms

import cn.nukkit.event.EventHandler
import cn.nukkit.event.EventPriority
import cn.nukkit.event.Listener
import cn.nukkit.event.player.PlayerFormRespondedEvent
import cn.nukkit.event.player.PlayerQuitEvent
import cn.nukkit.form.response.FormResponseCustom
import cn.nukkit.form.response.FormResponseModal
import cn.nukkit.form.response.FormResponseSimple
import cn.nukkit.form.window.FormWindowCustom
import cn.nukkit.form.window.FormWindowModal
import cn.nukkit.form.window.FormWindowSimple
import cn.nukkit.plugin.PluginBase
import com.xrookiefight.forms.response.CustomFormResponse
import com.xrookiefight.forms.response.ModalFormResponse
import com.xrookiefight.forms.response.SimpleFormResponse
import java.util.ArrayList

class Main : PluginBase(), Listener {

    override fun onEnable() {
        server.pluginManager.registerEvents(this, this)
    }

    @EventHandler(priority = EventPriority.HIGH)
    fun onFormResponse(event: PlayerFormRespondedEvent){
        val player = event.player
        val window = event.window
        val response = window.response

        if (Form.playersForm.containsKey(player.name)) {
            val temp = Form.playersForm[player.name]
            Form.playersForm.remove(player.name)

            if (response == null || event.wasClosed()) {
                when (temp) {
                    is CustomFormResponse -> temp.handle(player, null)
                    is ModalFormResponse -> temp.handle(player, null)
                    is SimpleFormResponse -> temp.handle(player, null)
                }
                return
            }

            when (window) {
                is FormWindowSimple -> {
                    val data = (response as FormResponseSimple).clickedButtonId
                    (temp as? SimpleFormResponse)?.handle(player, data)
                }

                is FormWindowCustom -> {
                    val data = ArrayList((response as FormResponseCustom).responses.values)
                    (temp as? CustomFormResponse)?.handle(player, data)
                }

                is FormWindowModal -> {
                    val data = (response as FormResponseModal).clickedButtonId
                    (temp as? ModalFormResponse)?.handle(player, data == 1)
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    fun onQuit(event: PlayerQuitEvent){
        Form.playersForm.remove(event.player.name)
    }
}
