package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	private SpellChecker sc;

	@BeforeEach
	void setUp() {
		sc = new SpellChecker();
	}

	// test 1
	@Test
	void countingWords() {
		int words = sc.wordCount();
		assertEquals(0, words);
	}

	// test 2
	@Test
	void addNewWord_IncreasesCount() {
		int before = sc.wordCount();
		sc.addWord("cat");
		assertEquals(before + 1, sc.wordCount());
	}

	// test 3
	@Test
	void addingDupWord_NoChangeinCount() {
		sc.addWord("cat");
		int afterFirst = sc.wordCount();
		sc.addWord("cat");
		assertEquals(afterFirst, sc.wordCount());
	}

	// test 4
	@Test
	void properSpelling() {
		sc.addWord("dog");
		assertTrue(sc.isCorrect("dog"));
	}

	// test 5
	@Test
	void improperSpelling() {
		sc.addWord("dog");
		assertFalse(sc.isCorrect("dob"));
	}

	// test 6
	@Test
	void isCorrect_ignoresCase() {
		sc.addWord("cat");
		assertTrue(sc.isCorrect("CAT"));
		assertTrue(sc.isCorrect("cAt"));
		assertTrue(sc.isCorrect("Cat"));
	}

	// test 7
	@Test
	void suggest_returnsFirstAlph() {
		sc.addWord("banana");
		sc.addWord("band");
		sc.addWord("bank");

		assertEquals("banana", sc.suggest("aaaa"));
	}

	@Test
	void suggest_returnsAlph_midCase() {
		sc.addWord("banana");
		sc.addWord("band");
		sc.addWord("bank");

		assertEquals("bank", sc.suggest("bamk"));
	}

	@Test
	void suggest_returnsLastAlph() {
		sc.addWord("banana");
		sc.addWord("band");
		sc.addWord("bank");

		assertEquals("bank", sc.suggest("zzzz"));
	}

	// test 8
	@Test
	void whenCorrect_returnsWord() {
		sc.addWord("bank");
		assertEquals("bank", sc.suggest("bank"));
	}

	// test 9 - remove a word and update count
	@Test
	void removeWord_removesAndDecreasesCount() {
		sc.addWord("cat");
		sc.addWord("dog");
		int before = sc.wordCount();

		assertTrue(sc.removeWord("cat"));
		assertEquals(before - 1, sc.wordCount());
		assertFalse(sc.isCorrect("cat"));
		assertTrue(sc.isCorrect("dog"));
	}

	// test 10 - clear should remove all words and reset count
	@Test
	void removeEverything_ResetCount() {
		sc.addWord("cat");
		sc.addWord("dog");
		assertTrue(sc.wordCount() > 0);

		sc.clear();

		assertEquals(0, sc.wordCount());
		assertFalse(sc.isCorrect("cat"));
		assertFalse(sc.isCorrect("dog"));
	}

}
