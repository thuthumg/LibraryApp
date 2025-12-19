package org.ttm.libraryapp

import androidx.navigation.NavType
import androidx.savedstate.SavedState
import org.ttm.libraryapp.feature.home.data.vos.BookVO

//object CustomNavType{
//
//    val BookVOType = object : NavType<BookVO>(isNullableAllowed = false){
//        override fun put(
//            bundle: SavedState,
//            key: String,
//            value: BookVO,
//        ) {
//            TODO("Not yet implemented")
//        }
//
//        override fun get(
//            bundle: SavedState,
//            key: String,
//        ): BookVO? {
//            TODO("Not yet implemented")
//        }
//
////        override fun serializeAsValue(value: BookVO): String {
////            return Uri.encode()
////        }
//        override fun parseValue(value: String): BookVO {
//            TODO("Not yet implemented")
//        }
//
//    }
//}