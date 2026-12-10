package com.example

import com.example.data.GamingContentRepository
import com.example.model.NewsCategory
import com.example.model.WeaponCategory
import com.example.viewmodel.MainViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun newsAndWeaponFilters_narrowResultsAccurately() {
    val viewModel = MainViewModel()
    viewModel.selectNewsCategory(NewsCategory.GAME_UPDATES)
    assertTrue(viewModel.uiState.value.filteredNews.isNotEmpty())
    assertTrue(viewModel.uiState.value.filteredNews.all { it.category == NewsCategory.GAME_UPDATES })

    viewModel.selectWeaponCategory(WeaponCategory.SNIPERS)
    assertTrue(viewModel.uiState.value.filteredWeapons.isNotEmpty())
    assertTrue(viewModel.uiState.value.filteredWeapons.all { it.category == WeaponCategory.SNIPERS })
  }

  @Test
  fun contactFormValidation_flagsMissingAndShortFields() {
    val viewModel = MainViewModel()
    viewModel.onNameChanged("")
    viewModel.onEmailChanged("notanemail")
    viewModel.onSubjectChanged("Hi")
    viewModel.onMessageChanged("short")
    viewModel.submitContactForm()

    val form = viewModel.uiState.value.contactForm
    assertNotNull(form.nameError)
    assertNotNull(form.emailError)
    assertNotNull(form.subjectError)
    assertNotNull(form.messageError)
  }

  @Test
  fun repository_containsAllRequiredCategories() {
    assertEquals(6, GamingContentRepository.newsItems.size)
    assertEquals(6, GamingContentRepository.characters.size)
    assertEquals(10, GamingContentRepository.weapons.size)
    assertEquals(5, GamingContentRepository.videos.size)
    assertEquals(6, GamingContentRepository.galleryItems.size)
    assertEquals(4, GamingContentRepository.socialLinks.size)
    assertNull(MainViewModel().uiState.value.activeNewsDetail)
  }
}
