package com.example.console.data.model

enum class ItemType {
    TASK, NOTE; //상수값들은 entries라는 곳에 저장하고 있음.

    companion object {
        fun fromInput(input: String): ItemType? =
            entries.firstOrNull {
                it.name.equals(input.trim(), ignoreCase = true)
            }
        //firstOrNull 사용자가 입력한 거에 저장된 거에 대응하는 게 있으면~
        //처음 나오는 상수값을 반환할 거란 뜻
        //name은 TASK, NOTE를 의미함
    }
}