package com.example.console.ui

import com.example.console.data.repository.ItemRepository
import com.example.console.enableUtf8Console
import com.example.console.service.ItemManager
import com.example.console.util.printItem
import com.example.console.util.readIntOnly
import com.example.console.util.readIntOrNull
import com.example.console.util.readItemType
import com.example.console.util.readNonBlankLine
import com.example.console.util.readPriorityOrNull
import com.example.console.util.readYesNo

fun main() {
    enableUtf8Console()

    val repo = ItemRepository()
    val service = ItemManager(repo)

    while (true) {
        printMenu()
        when (readIntOrNull("메뉴 선택 : ")) {
            1 -> handleAdd(service)
            2 -> handleList(service)
            3 -> handleSearch(service)
            4 -> handleToggle(service)
            5 -> handleDelete(service)
            6 -> {
                println("종료합니다.")
                return
            }

            null -> println("숫자를 입력하세요.")
            else -> println("1~6 중에서 선택하세요.")
        }
    }
    //data class의 장점: 그냥 데이터 구조만 명시하면 알아서 출력이 됨.
//    enableUtf8Console()
//    val item1 = Item(id = 1, title = "과제하기") // id랑 title은 초기화 상태가 없기 때문에 꼭 줘야 함.
//    val item2 = Item(id = 2, title = "과제하기2", done = true)
//    val item3 = Item(id = 3, title = "과제하기3", createdTime = "03-02 12:00")
//
//    println(item1)
//    println(item2)
//    println(item3)


//    Function 예제
//    val time1 = nowText()
//    println(time1)
//    val text1 = "    24     "
//    val result = text1.toIntOrNullSafe()
//    println(result)
//    val text2: String? = null
//    val result2 = text2.toIntOrNullSafe() ?:0
//    println(result2)
}

fun handleAdd(service: ItemManager) {
    val type = readItemType("타입(TASK/NOTE) : ")
    val title = readNonBlankLine("제목 : ")
    val priority = readPriorityOrNull("우선순위(P1/P2/P3) 또는 Enter(스킵) : ")

    val item = service.add(type, title, priority)
    println(item)
}

fun handleList(service: ItemManager) {
    val showDone = readYesNo("완료 항목도 볼까요? (y/n) : ")
    val items = service.list(showDone)
    if (items.isEmpty()) {
        println("등록된 항목이 없습니다.")
        return
    }
    items.forEachIndexed { index, item ->
        printItem(index, item)
    }

}

fun handleSearch(service: ItemManager){
    val keyword = readNonBlankLine("검색 키워드 : ")
    val items = service.search(keyword)
    //items에 키워드가 있는 아이템들이 들어간 상태, 출력하면 됨.
    println("----- 검색 결과 (${items.size}) -----")
    if (items.isEmpty()) {
        println("검색된 항목이 없습니다.")
        return
    }
    items.forEachIndexed { index, item ->
        printItem(index, item)
    }
}


fun handleToggle(service: ItemManager){
    //모든 리스트 보여주기
    val items = service.repo.findAll()
    items.forEachIndexed { index, item ->
        printItem(index, item)
    }
    //토글할 id 입력 받기 toggleDone은 숫자를 받아서 있으면 true 없으면 false를 줌 그리고 toggle도 해줌
    //readINtOrNull을 하면 정수면 정수로 받고, 정수가 아니면 null을 받음
    //1. 정수인데 id에 없는 경우 -> 아래에서 처리
    //2. 정수인데 id에 있는 경우 -> 아래에서 처리
    //3. null값이 온 경우 -> 다시 입력 받아야 함.

    val targetId = readIntOnly("토글할 id : ")
    val showDone = service.toggleDone(targetId)
    if(showDone) println("토글 완료")
    else println("입력한 id가 존재하지 않습니다.")
}

fun handleDelete(service: ItemManager){
    //모든 리스트 보여주기
    val items = service.repo.findAll()
    items.forEachIndexed { index, item ->
        printItem(index, item)
    }
    //id 입력 받기
    val targetId = readIntOnly("삭제할 id : ")
    val showDone = service.delete(targetId)
    if(showDone) println("삭제 완료")
    else println("입력한 id가 존재하지 않습니다.")
}

fun printMenu() {
    println()
    println("===== Smart Task & Note Manager =====")
    println("1. 항목 추가")
    println("2. 전체 목록 보기")
    println("3. 키워드 검색")
    println("4. 완료 토글")
    println("5. 항목 삭제하기")
    println("6. 종료")
}