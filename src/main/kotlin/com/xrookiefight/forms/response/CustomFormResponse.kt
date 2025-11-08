package com.xrookiefight.forms.response

import cn.nukkit.Player

interface CustomFormResponse : FormResponse {
    fun handle(targetPlayer: Player, data: List<Any>?)
}
