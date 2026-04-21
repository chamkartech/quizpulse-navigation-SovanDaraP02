package com.example.androidtrivia

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Int
import kotlin.jvm.JvmStatic

public data class GameWonFragmentArgs(
  public val numCorrect: Int,
  public val numQuestions: Int,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putInt("numCorrect", this.numCorrect)
    result.putInt("numQuestions", this.numQuestions)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("numCorrect", this.numCorrect)
    result.set("numQuestions", this.numQuestions)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): GameWonFragmentArgs {
      bundle.setClassLoader(GameWonFragmentArgs::class.java.classLoader)
      val __numCorrect : Int
      if (bundle.containsKey("numCorrect")) {
        __numCorrect = bundle.getInt("numCorrect")
      } else {
        throw IllegalArgumentException("Required argument \"numCorrect\" is missing and does not have an android:defaultValue")
      }
      val __numQuestions : Int
      if (bundle.containsKey("numQuestions")) {
        __numQuestions = bundle.getInt("numQuestions")
      } else {
        throw IllegalArgumentException("Required argument \"numQuestions\" is missing and does not have an android:defaultValue")
      }
      return GameWonFragmentArgs(__numCorrect, __numQuestions)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): GameWonFragmentArgs {
      val __numCorrect : Int?
      if (savedStateHandle.contains("numCorrect")) {
        __numCorrect = savedStateHandle["numCorrect"]
        if (__numCorrect == null) {
          throw IllegalArgumentException("Argument \"numCorrect\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"numCorrect\" is missing and does not have an android:defaultValue")
      }
      val __numQuestions : Int?
      if (savedStateHandle.contains("numQuestions")) {
        __numQuestions = savedStateHandle["numQuestions"]
        if (__numQuestions == null) {
          throw IllegalArgumentException("Argument \"numQuestions\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"numQuestions\" is missing and does not have an android:defaultValue")
      }
      return GameWonFragmentArgs(__numCorrect, __numQuestions)
    }
  }
}
