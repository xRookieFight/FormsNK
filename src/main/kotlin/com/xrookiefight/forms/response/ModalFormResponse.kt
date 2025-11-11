package com.xrookiefight.forms.response

import cn.nukkit.Player

interface ModalFormResponse : FormResponse {
    fun handle(player: Player, data: Boolean?)
}
