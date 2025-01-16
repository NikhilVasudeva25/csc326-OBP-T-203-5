/**
 * 
 */
package edu.ncsu.csc326.coffee_maker.repositories;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import edu.ncsu.csc326.coffee_maker.entity.Recipe;

/**
 * Tests Recipe repository
 */
@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class RecipeRepositoryTest {
	
	/** Reference to recipe repository */
	@Autowired
	private RecipeRepository recipeRepository;

	/**
	 * Sets up the test case.
	 * @throws java.lang.Exception if error
	 */
	@BeforeEach
	public void setUp() throws Exception {
		recipeRepository.deleteAll();
		
		Recipe recipe1 = new Recipe(1L, "Coffee", 50, 3, 0, 0, 0);
		Recipe recipe2 = new Recipe(2L, "Latte", 100, 3, 2, 1, 0);

		recipeRepository.save(recipe1);
		recipeRepository.save(recipe2);
	}

	@Test
	public void test() {
		fail("Not yet implemented");
	}

}
