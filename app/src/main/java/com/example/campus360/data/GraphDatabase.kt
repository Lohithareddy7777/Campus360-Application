package com.example.campus360.data

import com.example.campus360.model.EdgeType
import com.example.campus360.model.GraphEdge
import com.example.campus360.model.GraphNode

object GraphDatabase {


    val nodes: List<GraphNode> = listOf(

        GraphNode(id = "Start-J", block = "J", floor = 0),
        GraphNode(id = "Start-A", block = "A", floor = 0),
        GraphNode(id = "Start-H", block = "H", floor = 0),
        GraphNode(id = "Start-C", block = "C", floor = 0),
        GraphNode(id = "Start-D", block = "D", floor = 0),
        GraphNode(id = "Start-G", block = "G", floor = 0),

        GraphNode(id = "J101",           block = "J", floor = 1 ),
        GraphNode(id = "J102",           block = "J", floor = 1 ),
        GraphNode(id = "J103",           block = "J", floor = 1 ),
        GraphNode(id = "J104",           block = "J", floor = 1 ),
        GraphNode(id = "J105",           block = "J", floor = 1 ),
        GraphNode(id = "J106",           block = "J", floor = 1 ),
        GraphNode(id = "J107",           block = "J", floor = 1 ),
        GraphNode(id = "J108",           block = "J", floor = 1 ),
        GraphNode(id = "J109",           block = "J", floor = 1 ),
        GraphNode(id = "J110",           block = "J", floor = 1 ),
        GraphNode(id = "J201",           block = "J", floor = 2 ),
        GraphNode(id = "J202",           block = "J", floor = 2 ),
        GraphNode(id = "J203",           block = "J", floor = 2 ),
        GraphNode(id = "J204",           block = "J", floor = 2 ),
        GraphNode(id = "J205",           block = "J", floor = 2 ),
        GraphNode(id = "J206",           block = "J", floor = 2 ),
        GraphNode(id = "J207",           block = "J", floor = 2 ),
        GraphNode(id = "J208",           block = "J", floor = 2 ),
        GraphNode(id = "J209",           block = "J", floor = 2 ),
        GraphNode(id = "J210",           block = "J", floor = 2 ),
        GraphNode(id = "CAFETERIA_MAIN", block = "J", floor = 0),
        GraphNode(id = "WASHROOM_J0",    block = "J", floor = 0),
        GraphNode(id = "WASHROOM_J1",    block = "J", floor = 1),
        GraphNode(id = "WASHROOM_J2",    block = "J", floor = 2),
        GraphNode(id = "EMERGENCY_EXIT_J0",    block = "J", floor = 0),
        GraphNode(id = "EMERGENCY_EXIT_J1",    block = "J", floor = 1),
        GraphNode(id = "EMERGENCY_EXIT_J2",    block = "J", floor = 2),


        GraphNode(id = "LAB-C1",         block = "C", floor = 0),
        GraphNode(id = "LAB-C2",         block = "C", floor = 0),
        GraphNode(id = "C101",           block = "C", floor = 1 ),
        GraphNode(id = "C102",           block = "C", floor = 1 ),
        GraphNode(id = "C103",           block = "C", floor = 1 ),
        GraphNode(id = "C104",           block = "C", floor = 1 ),
        GraphNode(id = "C105",           block = "C", floor = 1 ),
        GraphNode(id = "C106",           block = "C", floor = 1 ),
        GraphNode(id = "C107",           block = "C", floor = 1 ),
        GraphNode(id = "C108",           block = "C", floor = 1 ),
        GraphNode(id = "C109",           block = "C", floor = 1 ),
        GraphNode(id = "C110",           block = "C", floor = 1 ),
        GraphNode(id = "C201",           block = "C", floor = 2 ),
        GraphNode(id = "C202",           block = "C", floor = 2 ),
        GraphNode(id = "C203",           block = "C", floor = 2 ),
        GraphNode(id = "C204",           block = "C", floor = 2 ),
        GraphNode(id = "C205",           block = "C", floor = 2 ),
        GraphNode(id = "C206",           block = "C", floor = 2 ),
        GraphNode(id = "C207",           block = "C", floor = 2 ),
        GraphNode(id = "C208",           block = "C", floor = 2 ),
        GraphNode(id = "C209",           block = "C", floor = 2 ),
        GraphNode(id = "C210",           block = "C", floor = 2 ),
        GraphNode(id = "WASHROOM_C0",    block = "C", floor = 0),
        GraphNode(id = "WASHROOM_C1",    block = "C", floor = 1),
        GraphNode(id = "WASHROOM_C2",    block = "C", floor = 2),
        GraphNode(id = "EMERGENCY_EXIT_C0",    block = "C", floor = 0),
        GraphNode(id = "EMERGENCY_EXIT_C1",    block = "C", floor = 1),
        GraphNode(id = "EMERGENCY_EXIT_C2",    block = "C", floor = 2),

        GraphNode(id = "ID",             block = "H", floor = 0),
        GraphNode(id = "LIB_MAIN",       block = "H", floor = 1),
        GraphNode(id = "EMERGENCY_EXIT_H0",    block = "H", floor = 0),
        GraphNode(id = "EMERGENCY_EXIT_H1",    block = "H", floor = 1),
        GraphNode(id = "WASHROOM_H0",    block = "H", floor = 0),
        GraphNode(id = "WASHROOM_H1",    block = "H", floor = 1),

        GraphNode(id = "SOG001",             block = "G", floor = 0),
        GraphNode(id = "SOG002",             block = "G", floor = 0),
        GraphNode(id = "SOG003",             block = "G", floor = 0),
        GraphNode(id = "SOG004",             block = "G", floor = 0),
        GraphNode(id = "SOG005",             block = "G", floor = 0),
        GraphNode(id = "SOG101",             block = "G", floor = 1),
        GraphNode(id = "SOG102",             block = "G", floor = 1),
        GraphNode(id = "SOG103",             block = "G", floor = 1),
        GraphNode(id = "SOG104",             block = "G", floor = 1),
        GraphNode(id = "SOG105",             block = "G", floor = 1),
        GraphNode(id = "EMERGENCY_EXIT_G0",    block = "G", floor = 0),
        GraphNode(id = "EMERGENCY_EXIT_G1",    block = "G", floor = 1),
        GraphNode(id = "WASHROOM_G0",    block = "G", floor = 0),
        GraphNode(id = "WASHROOM_G1",    block = "G", floor = 1),

        GraphNode(id = "THESIS",             block = "D", floor = 0),
        GraphNode(id = "LAB-D1",             block = "D", floor = 1),
        GraphNode(id = "LAB-D2",             block = "D", floor = 1),
        GraphNode(id = "EMERGENCY_EXIT_D0",    block = "D", floor = 0),
        GraphNode(id = "EMERGENCY_EXIT_D1",    block = "D", floor = 1),
        GraphNode(id = "WASHROOM_D0",    block = "D", floor = 0),
        GraphNode(id = "WASHROOM_D1",    block = "D", floor = 1),

        GraphNode(id = "RECEPTION",             block = "A", floor = 0),
        GraphNode(id = "MR",             block = "A", floor = 1),
        GraphNode(id = "EMERGENCY_EXIT_A0",    block = "A", floor = 0),
        GraphNode(id = "EMERGENCY_EXIT_A1",    block = "A", floor = 1),
        GraphNode(id = "WASHROOM_A0",    block = "A", floor = 0),
        GraphNode(id = "WASHROOM_A1",    block = "A", floor = 1),

        GraphNode(id = "A-H",    block = "H", floor = 1),
        GraphNode(id = "J-H",    block = "H", floor = 1),
        GraphNode(id = "G-H",    block = "G", floor = 1),
        GraphNode(id = "G-A",    block = "G", floor = 1),
        GraphNode(id = "D-G",    block = "G", floor = 1),
        GraphNode(id = "C-D",    block = "C", floor = 1),

        GraphNode(id = "INDOOR_GROUND",    block = "", floor = 0),
        GraphNode(id = "VOL_GROUND",    block = "", floor = 0),
        GraphNode(id = "PA-1",    block = "", floor = 0),
        GraphNode(id = "PA-2",    block = "", floor = 0),
    )


    val edges: List<GraphEdge> = listOf(

        GraphEdge(from = "J101",                  to = "J102", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J102",                  to = "J101", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J102",                  to = "J103", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J103",                  to = "J102", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J103",                  to = "J104", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J104",                  to = "J103", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J104",                  to = "J105", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J105",                  to = "J104", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J105",                  to = "J106", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J106",                  to = "J105", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J106",                  to = "J107", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J107",                  to = "J106", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J107",                  to = "J108", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J108",                  to = "J107", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J108",                  to = "J109", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J109",                  to = "J108", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J109",                  to = "J110", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J110",                  to = "J109", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J110",                  to = "J201", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "J201",                  to = "J110", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "J201",                  to = "J202", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J202",                  to = "J201", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J202",                  to = "J203", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J203",                  to = "J202", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J203",                  to = "J204", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J204",                  to = "J203", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J204",                  to = "J205", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J205",                  to = "J204", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J205",                  to = "J206", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J206",                  to = "J205", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J206",                  to = "J207", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J207",                  to = "J206", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J207",                  to = "J208", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J208",                  to = "J207", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J208",                  to = "J209", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J209",                  to = "J208", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J209",                  to = "J210", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "J210",                  to = "J209", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "J101",                  to = "J210", distance = 1, EdgeType.STAIRS),
        GraphEdge(from = "J210",                  to = "J101", distance = 1, EdgeType.STAIRS),

        GraphEdge(from = "Start-J", to = "CAFETERIA_MAIN", distance = 1, EdgeType.CONNECTOR),
        GraphEdge(from = "CAFETERIA_MAIN",        to = "Start-J", distance = 1, EdgeType.CONNECTOR),

        GraphEdge(from = "CAFETERIA_MAIN",        to = "J101", distance = 1, EdgeType.STAIRS),
        GraphEdge(from = "J101",        to = "CAFETERIA_MAIN", distance = 1, EdgeType.STAIRS),

        GraphEdge(from = "CAFETERIA_MAIN",        to = "J110", distance = 1, EdgeType.STAIRS),
        GraphEdge(from = "J110",        to = "CAFETERIA_MAIN", distance = 1, EdgeType.STAIRS),

        GraphEdge(from = "CAFETERIA_MAIN",        to = "EMERGENCY_EXIT_J0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_J0",        to = "CAFETERIA_MAIN", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "J101",        to = "EMERGENCY_EXIT_J1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_J1",        to = "J101", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "J201",        to = "EMERGENCY_EXIT_J2", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_J2",        to = "J201", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "J110",        to = "WASHROOM_J1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_J1",        to = "J110", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "J210",        to = "WASHROOM_J2", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_J2",        to = "J210", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "CAFETERIA_MAIN",        to = "WASHROOM_J0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_J0",        to = "CAFETERIA_MAIN", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "J110",        to = "J-H", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "J-H",        to = "J110", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-H",        to = "ID", distance = 1, EdgeType.CONNECTOR),
        GraphEdge(from = "ID",        to = "Start-H", distance = 1, EdgeType.CONNECTOR),

        GraphEdge(from = "ID",        to = "WASHROOM_H0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_H0",        to = "ID", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "ID",        to = "EMERGENCY_EXIT_H0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_H0",        to = "ID", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "ID",        to = "LIB_MAIN", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "LIB_MAIN",        to = "ID", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "J-H",        to = "LIB_MAIN", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "LIB_MAIN",        to = "J-H", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "LIB_MAIN",        to = "WASHROOM_H1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_H1",        to = "LIB_MAIN", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "LIB_MAIN",        to = "EMERGENCY_EXIT_H1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_H1",        to = "LIB_MAIN", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "LIB_MAIN",        to = "A-H", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "A-H",        to = "LIB_MAIN", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "LIB_MAIN",        to = "G-H", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "G-H",        to = "LIB_MAIN", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "MR",        to = "A-H", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "A-H",        to = "MR", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "MR",        to = "EMERGENCY_EXIT_A1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_A1",        to = "MR", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "MR",        to = "WASHROOM_A1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_A1",        to = "MR", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "MR",        to = "RECEPTION", distance = 5, EdgeType.STAIRS),
        GraphEdge(from = "RECEPTION",        to = "MR", distance = 5, EdgeType.STAIRS),

        GraphEdge(from = "WASHROOM_A0",        to = "RECEPTION", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "RECEPTION",        to = "WASHROOM_A0", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "WASHROOM_A0",        to = "RECEPTION", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "RECEPTION",        to = "WASHROOM_A0", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-A",        to = "RECEPTION", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "RECEPTION",        to = "Start-A", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "MR",        to = "G-A", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "G-A",        to = "MR", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "SOG101",        to = "G-A", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "G-A",        to = "SOG101", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "SOG101",        to = "G-H", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "G-H",        to = "SOG101", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "SOG105",        to = "WASHROOM_G1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_G1",        to = "SOG105", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "SOG101",        to = "EMERGENCY_EXIT_G1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_G1",        to = "SOG101", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "SOG101",        to = "SOG102", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "SOG102",        to = "SOG101", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "SOG102",        to = "SOG103", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "SOG103",        to = "SOG102", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "SOG103",        to = "SOG104", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "SOG104",        to = "SOG103", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "SOG104",        to = "SOG105", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "SOG105",        to = "SOG104", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "SOG101",        to = "SOG001", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "SOG001",        to = "SOG101", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "SOG105",        to = "SOG005", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "SOG005",        to = "SOG105", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "SOG005",        to = "WASHROOM_G0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_G0",        to = "SOG105", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "SOG001",        to = "EMERGENCY_EXIT_G0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_G0",        to = "SOG001", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "SOG001",        to = "SOG002", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "SOG002",        to = "SOG001", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "SOG002",        to = "SOG003", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "SOG003",        to = "SOG002", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "SOG003",        to = "SOG004", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "SOG004",        to = "SOG003", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "SOG004",        to = "SOG005", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "SOG005",        to = "SOG004", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "SOG101",        to = "D-G", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "D-G",        to = "SOG101", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "SOG101",        to = "D-G", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "D-G",        to = "SOG101", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-G",        to = "SOG001", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "SOG001",        to = "Start-G", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "LAB-D2",        to = "D-G", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "D-G",        to = "LAB-D2", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-D",        to = "THESIS", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "THESIS",        to = "Start-D", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "THESIS",        to = "EMERGENCY_EXIT_D0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_D0",        to = "THESIS", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "THESIS",        to = "WASHROOM_D0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_D0",        to = "THESIS", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "THESIS",        to = "LAB-D2", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "LAB-D2",        to = "THESIS", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "THESIS",        to = "LAB-D1", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "LAB-D1",        to = "THESIS", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "LAB-D1",        to = "LAB-D2", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "LAB-D2",        to = "LAB-D1", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "LAB-D2",        to = "WASHROOM_D1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_D1",        to = "LAB-D2", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "LAB-D1",        to = "EMERGENCY_EXIT_D1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_D1",        to = "LAB-D1", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "LAB-D1",        to = "C-D", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "C-D",        to = "LAB-D1", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "C105",        to = "C-D", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "C-D",        to = "C105", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-C",        to = "LAB-C1", distance = 10, EdgeType.CONNECTOR),
        GraphEdge(from = "LAB-C1",        to = "Start-C", distance = 10, EdgeType.CONNECTOR),

        GraphEdge(from = "LAB-C1",        to = "LAB-C2", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "LAB-C2",        to = "LAB-C1", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "LAB-C2",        to = "WASHROOM_C0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_C0",        to = "LAB-C2", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "LAB-C1",        to = "EMERGENCY_EXIT_C0", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_C0",        to = "LAB-C1", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "C110",        to = "LAB-C2", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "LAB-C2",        to = "C110", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "C101",        to = "LAB-C1", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "LAB-C1",        to = "C101", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "C101",                  to = "C102", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C102",                  to = "C101", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C102",                  to = "C103", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C103",                  to = "C102", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C103",                  to = "C104", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C104",                  to = "C103", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C104",                  to = "C105", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C105",                  to = "C104", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C105",                  to = "C106", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C106",                  to = "C105", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C106",                  to = "C107", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C107",                  to = "C106", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C107",                  to = "C108", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C108",                  to = "C107", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C108",                  to = "C109", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C109",                  to = "C108", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C109",                  to = "C110", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C110",                  to = "C109", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C110",                  to = "C201", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "C201",                  to = "C110", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "C201",                  to = "C202", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C202",                  to = "C201", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C202",                  to = "C203", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C203",                  to = "C202", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C203",                  to = "C204", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C204",                  to = "C203", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C204",                  to = "C205", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C205",                  to = "C204", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C205",                  to = "C206", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C206",                  to = "C205", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C206",                  to = "C207", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C207",                  to = "C206", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C207",                  to = "C208", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C208",                  to = "C207", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C208",                  to = "C209", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C209",                  to = "C208", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C209",                  to = "C210", distance = 1, EdgeType.CORRIDOR),
        GraphEdge(from = "C210",                  to = "C209", distance = 1, EdgeType.CORRIDOR),

        GraphEdge(from = "C101",                  to = "C210", distance = 2, EdgeType.STAIRS),
        GraphEdge(from = "C210",                  to = "C101", distance = 2, EdgeType.STAIRS),

        GraphEdge(from = "C110",        to = "WASHROOM_C1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_C1",        to = "C110", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "C101",        to = "EMERGENCY_EXIT_C1", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_C1",        to = "C101", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "C201",        to = "WASHROOM_C2", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "WASHROOM_C2",        to = "C201", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "C210",        to = "EMERGENCY_EXIT_C2", distance = 5, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_C2",        to = "C210", distance = 5, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-C",        to = "EMERGENCY_EXIT_C2", distance = 5, EdgeType.STAIRS),
        GraphEdge(from = "EMERGENCY_EXIT_C2",        to = "Start-C", distance = 5, EdgeType.STAIRS),

        GraphEdge(from = "Start-C",        to = "EMERGENCY_EXIT_C1", distance = 3, EdgeType.STAIRS),
        GraphEdge(from = "EMERGENCY_EXIT_C1",        to = "Start-C", distance = 3, EdgeType.STAIRS),

        GraphEdge(from = "Start-C",        to = "EMERGENCY_EXIT_C0", distance = 1, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_C0",        to = "Start-C", distance = 1, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-J",        to = "EMERGENCY_EXIT_J2", distance = 5, EdgeType.STAIRS),
        GraphEdge(from = "EMERGENCY_EXIT_J2",        to = "Start-J", distance = 5, EdgeType.STAIRS),

        GraphEdge(from = "Start-J",        to = "EMERGENCY_EXIT_J1", distance = 3, EdgeType.STAIRS),
        GraphEdge(from = "EMERGENCY_EXIT_J1",        to = "Start-J", distance = 3, EdgeType.STAIRS),

        GraphEdge(from = "Start-J",        to = "EMERGENCY_EXIT_J0", distance = 1, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_J0",        to = "Start-J", distance = 1, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-A",        to = "EMERGENCY_EXIT_A1", distance = 3, EdgeType.STAIRS),
        GraphEdge(from = "EMERGENCY_EXIT_A1",        to = "Start-A", distance = 3, EdgeType.STAIRS),

        GraphEdge(from = "Start-A",        to = "EMERGENCY_EXIT_A0", distance = 1, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_A0",        to = "Start-A", distance = 1, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-H",        to = "EMERGENCY_EXIT_H1", distance = 3, EdgeType.STAIRS),
        GraphEdge(from = "EMERGENCY_EXIT_H1",        to = "Start-H", distance = 3, EdgeType.STAIRS),

        GraphEdge(from = "Start-H",        to = "EMERGENCY_EXIT_H0", distance = 1, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_H0",        to = "Start-H", distance = 1, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-G",        to = "EMERGENCY_EXIT_G1", distance = 3, EdgeType.STAIRS),
        GraphEdge(from = "EMERGENCY_EXIT_G1",        to = "Start-G", distance = 3, EdgeType.STAIRS),

        GraphEdge(from = "Start-G",        to = "EMERGENCY_EXIT_G0", distance = 1, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_G0",        to = "Start-G", distance = 1, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-D",        to = "EMERGENCY_EXIT_D1", distance = 3, EdgeType.STAIRS),
        GraphEdge(from = "EMERGENCY_EXIT_D1",        to = "Start-D", distance = 3, EdgeType.STAIRS),

        GraphEdge(from = "Start-D",        to = "EMERGENCY_EXIT_D0", distance = 1, EdgeType.CONNECTOR),
        GraphEdge(from = "EMERGENCY_EXIT_D0",        to = "Start-D", distance = 1, EdgeType.CONNECTOR),

        GraphEdge(from = "Start-A",        to = "Start-C", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-C",        to = "Start-A", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-A",        to = "Start-D", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-D",        to = "Start-A", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-A",        to = "Start-G", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-G",        to = "Start-A", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-A",        to = "Start-H", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-H",        to = "Start-A", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-A",        to = "Start-J", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-J",        to = "Start-A", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-C",        to = "Start-D", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-D",        to = "Start-C", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-C",        to = "Start-G", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-G",        to = "Start-C", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-C",        to = "Start-H", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-H",        to = "Start-C", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-C",        to = "Start-J", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-J",        to = "Start-C", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-D",        to = "Start-G", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-G",        to = "Start-D", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-D",        to = "Start-H", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-H",        to = "Start-D", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-D",        to = "Start-J", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-J",        to = "Start-D", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-G",        to = "Start-H", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-H",        to = "Start-G", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-G",        to = "Start-J", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-J",        to = "Start-G", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-H",        to = "Start-J", distance = 15, EdgeType.PATH),
        GraphEdge(from = "Start-J",        to = "Start-H", distance = 15, EdgeType.PATH),

        GraphEdge(from = "Start-A",        to = "PA-1", distance = 5, EdgeType.PATH),
        GraphEdge(from = "PA-1",        to = "Start-A", distance = 5, EdgeType.PATH),

        GraphEdge(from = "Start-A",        to = "PA-2", distance = 7, EdgeType.PATH),
        GraphEdge(from = "PA-2",        to = "Start-A", distance = 7, EdgeType.PATH),

        GraphEdge(from = "Start-C",        to = "PA-1", distance = 5, EdgeType.PATH),
        GraphEdge(from = "PA-1",        to = "Start-C", distance = 5, EdgeType.PATH),

        GraphEdge(from = "Start-C",        to = "PA-2", distance = 9, EdgeType.PATH),
        GraphEdge(from = "PA-2",        to = "Start-C", distance = 9, EdgeType.PATH),

        GraphEdge(from = "Start-D",        to = "PA-1", distance = 3, EdgeType.PATH),
        GraphEdge(from = "PA-1",        to = "Start-D", distance = 3, EdgeType.PATH),

        GraphEdge(from = "Start-D",        to = "PA-2", distance = 5, EdgeType.PATH),
        GraphEdge(from = "PA-2",        to = "Start-D", distance = 5, EdgeType.PATH),

        GraphEdge(from = "Start-G",        to = "PA-1", distance = 2, EdgeType.PATH),
        GraphEdge(from = "PA-1",        to = "Start-G", distance = 2, EdgeType.PATH),

        GraphEdge(from = "Start-G",        to = "PA-2", distance = 6, EdgeType.PATH),
        GraphEdge(from = "PA-2",        to = "Start-G", distance = 6, EdgeType.PATH),

        GraphEdge(from = "Start-H",        to = "PA-1", distance = 7, EdgeType.PATH),
        GraphEdge(from = "PA-1",        to = "Start-H", distance = 7, EdgeType.PATH),

        GraphEdge(from = "Start-H",        to = "PA-2", distance = 5, EdgeType.PATH),
        GraphEdge(from = "PA-2",        to = "Start-H", distance = 5, EdgeType.PATH),

        GraphEdge(from = "Start-J",        to = "PA-1", distance = 10, EdgeType.PATH),
        GraphEdge(from = "PA-1",        to = "Start-J", distance = 10, EdgeType.PATH),

        GraphEdge(from = "Start-J",        to = "PA-2", distance = 5, EdgeType.PATH),
        GraphEdge(from = "PA-2",        to = "Start-J", distance = 5, EdgeType.PATH),


        GraphEdge(from = "Start-A",        to = "VOL_GROUND", distance = 5, EdgeType.PATH),
        GraphEdge(from = "VOL_GROUND",        to = "Start-A", distance = 5, EdgeType.PATH),

        GraphEdge(from = "Start-A",        to = "INDOOR_GROUND", distance = 7, EdgeType.PATH),
        GraphEdge(from = "INDOOR_GROUND",        to = "Start-A", distance = 7, EdgeType.PATH),

        GraphEdge(from = "Start-C",        to = "VOL_GROUND", distance = 5, EdgeType.PATH),
        GraphEdge(from = "VOL_GROUND",        to = "Start-C", distance = 5, EdgeType.PATH),

        GraphEdge(from = "Start-C",        to = "INDOOR_GROUND", distance = 9, EdgeType.PATH),
        GraphEdge(from = "INDOOR_GROUND",        to = "Start-C", distance = 9, EdgeType.PATH),

        GraphEdge(from = "Start-D",        to = "VOL_GROUND", distance = 3, EdgeType.PATH),
        GraphEdge(from = "VOL_GROUND",        to = "Start-D", distance = 3, EdgeType.PATH),

        GraphEdge(from = "Start-D",        to = "INDOOR_GROUND", distance = 5, EdgeType.PATH),
        GraphEdge(from = "INDOOR_GROUND",        to = "Start-D", distance = 5, EdgeType.PATH),

        GraphEdge(from = "Start-G",        to = "VOL_GROUND", distance = 2, EdgeType.PATH),
        GraphEdge(from = "VOL_GROUND",        to = "Start-G", distance = 2, EdgeType.PATH),

        GraphEdge(from = "Start-G",        to = "INDOOR_GROUND", distance = 6, EdgeType.PATH),
        GraphEdge(from = "INDOOR_GROUND",        to = "Start-G", distance = 6, EdgeType.PATH),

        GraphEdge(from = "Start-H",        to = "VOL_GROUND", distance = 7, EdgeType.PATH),
        GraphEdge(from = "VOL_GROUND",        to = "Start-H", distance = 7, EdgeType.PATH),

        GraphEdge(from = "Start-H",        to = "INDOOR_GROUND", distance = 5, EdgeType.PATH),
        GraphEdge(from = "INDOOR_GROUND",        to = "Start-H", distance = 5, EdgeType.PATH),

        GraphEdge(from = "Start-J",        to = "VOL_GROUND", distance = 10, EdgeType.PATH),
        GraphEdge(from = "VOL_GROUND",        to = "Start-J", distance = 10, EdgeType.PATH),

        GraphEdge(from = "Start-J",        to = "INDOOR_GROUND", distance = 5, EdgeType.PATH),
        GraphEdge(from = "INDOOR_GROUND",        to = "Start-J", distance = 5, EdgeType.PATH)
    )

    private val adjacency: Map<String, List<GraphEdge>> by lazy {
        edges.groupBy { it.from }
    }

    fun getNode(id: String): GraphNode? =
        nodes.find { it.id == id }

    fun getOutgoingEdges(nodeId: String): List<GraphEdge> =
        adjacency[nodeId] ?: emptyList()

    fun getEdge(from: String, to: String): GraphEdge? =
        edges.firstOrNull { it.from == from && it.to == to }
}