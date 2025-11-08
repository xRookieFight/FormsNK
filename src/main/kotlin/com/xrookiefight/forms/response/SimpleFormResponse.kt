package com.xrookiefight.forms.response

import cn.nukkit.Player

interface SimpleFormResponse : FormResponse {
    fun handle(player: Player, data: Int?) {}
}
