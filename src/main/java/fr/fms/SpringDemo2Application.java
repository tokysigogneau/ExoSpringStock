package fr.fms;

import fr.fms.dao.ArticleRepository;
import fr.fms.dao.CategoryRepository;
import fr.fms.entities.Article;
import fr.fms.entities.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class SpringDemo2Application implements CommandLineRunner {
	@Autowired
	private CategoryRepository categoryRepository;

	@Autowired
	private ArticleRepository articleRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringDemo2Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		Category smartphone = categoryRepository.save(new Category("Smartphone"));
//		Category pc = categoryRepository.save(new Category("PC"));
//		Category tablet =  categoryRepository.save(new Category("Tablet"));
//
//		articleRepository.save(new Article("Samsung","S10",250, smartphone));
//		articleRepository.save(new Article("Iphone","2",9, smartphone));
//		articleRepository.save(new Article("Xiaomi","MI10",400, smartphone));
//		articleRepository.save(new Article("Xiaomi","MI13 Pro",800, smartphone));
//		articleRepository.save(new Article("Nokia","Old Stuff",260, smartphone));
//		articleRepository.save(new Article("Blackberry","Slide model",499, smartphone));
//		articleRepository.save(new Article("Huawei","China Spy",270, smartphone));
//		articleRepository.save(new Article("Samsung","A130",260, smartphone));
//		articleRepository.save(new Article("Iphone","13",300, smartphone));
//		articleRepository.save(new Article("Google","Pixel 12",550, smartphone));
//		articleRepository.save(new Article("Nothing Phone","Nothing",0, smartphone));
//		articleRepository.save(new Article("Futura","10GenAI",260, smartphone));






//
//		articleRepository.save(new Article("Samsung","GalaxyTab",3000, tablet));
//		articleRepository.save(new Article("Apple","Ipad",4000, tablet));
//
//		articleRepository.save(new Article("Asus","Jsp quoi",2700, pc));

//		for (Article article: articleRepository.findByBrand("Samsung")){
//			System.out.println(article);
//		}

		//Display articles by category
//		for (Article article: articleRepository.findByCategoryId(1L)){
//			System.out.println(article);
//		}

//		1.2 :
		// Display all articles
//		for (Article article: articleRepository.findAll()){
//			System.out.println(article);
//		}


//		1.3
//		//Display articles that contains certain name and certain description
//		for (Article article: articleRepository.findByBrandContainsAndDescriptionContains("sung","10")){
//			System.out.println(article);
//		}

//		1.4
		// Delete article by ID
//		articleRepository.deleteById(1L);
//		System.out.println("Item deleted ");

//		1.5
		// Update article by ID
//

//		1.6
		//Category name ascending order
//		for (Category category: categoryRepository.findAllByOrderByNameAsc()){
//			System.out.println(category);
//		}

		//Category name descending order
//		for (Category category: categoryRepository.findAllByOrderByNameDesc()){
//			System.out.println(category);
//		}

//		1.7
		// Display the 5 most expensive articles
//		for (Article article: articleRepository.findTop5ByOrderByPriceDesc()){
//			System.out.println(article);
//		}

//		TP SHOP
		//Use scanner to interact in console

		Scanner scanner = new Scanner(System.in);

		/// //////////////////////////////////
		//Program console start
		//region Program Menu

		System.out.println("Bienvenue dans notre application de gestion d'articles ! vivement la couche web pour faire un truc moche ailleurs");
		System.out.println(" 1: Afficher tous les articles sans pagination");
		System.out.println(" 2: Afficher tous les articles 5 par 5");
		System.out.println("*****************************");
		System.out.println(" 3: Ajouter un article");
		System.out.println(" 4: Afficher un article");
		System.out.println(" 5: Supprimer un article");
		System.out.println(" 6: Modifier un article");
		System.out.println("*****************************");
		System.out.println(" 7: Ajouter une catégorie");
		System.out.println(" 8: Afficher une catégorie");
		System.out.println(" 9: Supprimer une catégorie");
		System.out.println(" 10: Modifier une catégorie");
		System.out.println(" 11: Afficher tous les articles d'une catégorie");
		System.out.println("*****************************");
		System.out.println(" 12: Sortir du programme");

		int program_number = 0;
		try {
			program_number = scanner.nextInt();
			scanner.nextLine();
		} catch (Exception e){
			System.out.println("Choisissez un nombre correct");
		}

		if (program_number == 0){
			run();
		}

		//endregion

		//Display all articles
		else if (program_number == 1) {

			String exit = "";

			while (!exit.equals("e")){
				List<Article> allArticles = articleRepository.findAll();
				System.out.println("----------------------------------------");
				System.out.printf("%-5s", "ID");
				System.out.printf("%-15s", "Brand");
				System.out.printf("%-20s", "Description");
				System.out.printf("%-7s", "Price");
				System.out.println();
				for (Article article: allArticles){

					System.out.printf("%-5s", article.getId());
					System.out.printf("%-15s", article.getBrand());
					System.out.printf("%-20s", article.getDescription());
					System.out.printf("%-7s", article.getPrice());

					System.out.println();

				}
				System.out.println("----------------------------------------");

				System.out.println("Pour revenir au menu précédent entrez : e");
				String user_choice;
				try {
					user_choice = scanner.nextLine();
				} catch (Exception e) {
					throw new RuntimeException(e);
				}

				if (user_choice.equals("e")){
					run();
				}

			}


		}

		//Display articles 5 by 5
		else if (program_number == 2 ) {

			int page = 0;
			String exit = "";

			while (!exit.equals("e")) {

				int index_start = page * 5;
				int nb_of_elements = 5;

				List<Article> allArticles = articleRepository.findAll();

				int index_end = Math.min(index_start + nb_of_elements, allArticles.size());

				for (int i = index_start; i < index_end; i++) {
					System.out.println(allArticles.get(i));
				}

				System.out.println("Vous êtes sur la page n°" + (page + 1));
				System.out.println("n = page suivante, p = page précédente, e = quitter");

				String user_choice = scanner.nextLine();

				if (user_choice.equals("n")) {
					if (index_end < allArticles.size()) {
						page += 1;
					} else {
						System.out.println("Vous êtes à la dernière page");
					}

				}
				else if (user_choice.equals("p")) {
					if (page > 0) {
						page -= 1;
					} else {
						System.out.println("Vous êtes à la première page");
					}

				}
				else if (user_choice.equals("e")) {
					exit = "e";

				}
				else {
					System.out.println("n = page suivante, p = page précédente, e = quitter");
				}
			}
		}

		//Create an Article
		else if (program_number == 3) {

			String exit = "";

			while (!exit.equals("e")) {

				//select category
				List<Category> allCategory = categoryRepository.findAll();

				System.out.println("----------------------------------------");
				System.out.printf("%-5s", "ID");
				System.out.printf("%-15s", "Category");
				System.out.println("");

				for (Category category : allCategory) {

					System.out.printf("%-5s", category.getId());
					System.out.printf("%-15s", category.getName());
					System.out.println("");
				}

				System.out.println("Choisissez votre catégorie par l'ID");

				//convert the user input to Long type
//			int categoryIDInt = scanner.nextInt();
				Long categoryIDLong = (long) scanner.nextInt();
				scanner.nextLine();

				Category new_article_category = new Category();

				try {
					new_article_category = categoryRepository.getReferenceById(categoryIDLong);
				} catch (Exception e) {
					System.out.println("La catégorie n'existe pas");
					throw new RuntimeException(e);

				}
				System.out.println("Catégorie choisie : ");
				System.out.println(new_article_category);


				//create article
				//brand - description - price - category_id

				System.out.println("Quel est la marque de l'article ?");
				String new_article_brand = scanner.nextLine();
				System.out.println(new_article_brand);

				System.out.println("Quel est la description de l'article ?");
				String new_article_description = scanner.nextLine();

				System.out.println("Quel est le prix de l'article ?");
				Double new_article_price = (double) scanner.nextInt();
				scanner.nextLine();

				/// CREATION IN DATABASE
				articleRepository.save(new Article(
						new_article_brand,
						new_article_description,
						new_article_price,
						new_article_category
				));

				System.out.println("Pour créer un autre article: écrivez 'oui'");
				System.out.println("Pour quitter: écrivez 'e'");
				String user_choice;

				try {
					user_choice = scanner.nextLine();
				} catch (Exception e) {
					System.out.println("Pour créer un autre article: écrivez 'oui'");
					System.out.println("Pour quitter: écrivez 'e'");
					throw new RuntimeException(e);
				}

				if (user_choice.equals("e")){
					run();
				}


			}
		}

		//Afficher un Article
		else if (program_number == 4) {

			String exit = "";

			while (!exit.equals("e")) {

				System.out.println("Choisissez l'ID de l'article que vous voulez afficher");
				Long article_to_display_ID = (long) scanner.nextInt();
				scanner.nextLine();

				Article shop_article;

				try	{
					shop_article = articleRepository.getReferenceById(article_to_display_ID);

				} catch (Exception e) {
					System.out.println("L'article n'existe pas");
					throw new RuntimeException(e);
				}
				System.out.println("Article trouvé : ");
				System.out.println( "Marque : " +
						shop_article.getBrand() + " | Description :  "+
						shop_article.getDescription() + " | Prix : "+
						shop_article.getPrice() + " | Catégorie :  " +
						shop_article.getCategory().getName()
				);

				System.out.println("Pour afficher un autre article: écrivez 'oui'");
				System.out.println("Pour quitter: écrivez 'e'");
				String user_choice;

				try {
					user_choice = scanner.nextLine();
				} catch (Exception e) {
					System.out.println("Pour afficher un autre article: écrivez 'oui'");
					System.out.println("Pour quitter: écrivez 'e'");
					throw new RuntimeException(e);
				}

				if (user_choice.equals("e")){
					run();
				}


			}
		}

		//Delete an Article
		else if (program_number == 5) {

			String exit = "";

			while (!exit.equals("e")) {


				List<Article> allArticles = articleRepository.findAll();
				System.out.println("----------------------------------------");
				System.out.printf("%-5s", "ID");
				System.out.printf("%-15s", "Brand");
				System.out.printf("%-20s", "Description");
				System.out.printf("%-7s", "Price");
				System.out.println();
				for (Article article: allArticles){


					System.out.printf("%-5s", article.getId());
					System.out.printf("%-15s", article.getBrand());
					System.out.printf("%-20s", article.getDescription());
					System.out.printf("%-7s", article.getPrice());

					System.out.println();

				}
				System.out.println("----------------------------------------");

				System.out.println("Choisissez un article à supprimer par son ID");
				Long article_to_delete = (long) scanner.nextInt();
				scanner.nextLine();

				articleRepository.deleteById(article_to_delete);
				System.out.println("L'article a été supprimé !");

				System.out.println("Pour supprimer un autre article: écrivez 'oui'");
				System.out.println("Pour quitter: écrivez 'e'");
				String user_choice;

				try {
					user_choice = scanner.nextLine();
				} catch (Exception e) {
					System.out.println("Pour supprimer un autre article: écrivez 'oui'");
					System.out.println("Pour quitter: écrivez 'e'");
					throw new RuntimeException(e);
				}

				if (user_choice.equals("e")){
					run();
				}


			}
		}

		//Edit an article
		else if (program_number == 6) {
			System.out.println("Cette option n'est pas mise en place encore");
			System.out.println("Pour quitter entrez: e");
			String user_choice = scanner.nextLine();
			run();


		}

		//Add new category
		else if (program_number == 7) {

			String exit = "";

			while (!exit.equals("e")) {


				System.out.println("Saisissez le nom de la catégorie à ajouter");
				String new_category = scanner.nextLine();
				categoryRepository.save(new Category(new_category));
				System.out.println("La catégorie " + new_category + " a été ajoutée avec succès ");

				System.out.println("----------------------------------");
				System.out.println("Pour ajouter une autre catégorie: écrivez 'oui'");
				System.out.println("Pour quitter: écrivez 'e'");
				String user_choice;

				try {
					user_choice = scanner.nextLine();
				} catch (Exception e) {
					System.out.println("Pour ajouter une autre catégorie: écrivez 'oui'");
					System.out.println("Pour quitter: écrivez 'e'");
					throw new RuntimeException(e);
				}

				if (user_choice.equals("e")){
					run();
				}
			}


		}

		//Display a Category
		else if (program_number == 8) {

			String exit = "";

			while (!exit.equals("e")) {

				System.out.println("Choisissez l'ID de la catégorie que vous voulez afficher");
				Long category_to_display_ID = (long) scanner.nextInt();
				scanner.nextLine();

				Category shop_category;

				try {
					shop_category = categoryRepository.getReferenceById(category_to_display_ID);

				} catch (Exception e) {
					System.out.println("La catégorie n'existe pas");
					throw new RuntimeException(e);
				}
				System.out.println("Catégorie trouvée : ");
				System.out.println("ID : " +
						shop_category.getId() + " | Nom :  " +
						shop_category.getName()
				);

				System.out.println("----------------------------------");
				System.out.println("Pour afficher une autre catégorie: écrivez 'oui'");
				System.out.println("Pour quitter: écrivez 'e'");
				String user_choice;

				try {
					user_choice = scanner.nextLine();
				} catch (Exception e) {
					System.out.println("Pour afficher un autre article: écrivez 'oui'");
					System.out.println("Pour quitter: écrivez 'e'");
					throw new RuntimeException(e);
				}

				if (user_choice.equals("e")){
					run();
				}

			}
		}

		//Delete a Category
		else if (program_number == 9) {

			String exit = "";

			while (!exit.equals("e")) {

				List<Category> all_category = categoryRepository.findAll();
				System.out.printf("%-5s", "ID");
				System.out.printf("%-15s", "Catégorie");

				for (Category category : all_category) {
					System.out.printf("%-5s", category.getId());
					System.out.printf("%-15s", category.getName());
					System.out.println("");
				}

				System.out.println("Choisissez l'ID de la catégorie que vous voulez supprimer");
				Long categorie_id_delete = (long) scanner.nextInt();
				scanner.nextLine();

				categoryRepository.deleteById(categorie_id_delete);

				System.out.println("La catégorie a été supprimée avec succès");

				System.out.println("----------------------------------");
				System.out.println("Pour supprimer une autre catégorie: écrivez 'oui'");
				System.out.println("Pour quitter: écrivez 'e'");
				String user_choice;

				try {
					user_choice = scanner.nextLine();
				} catch (Exception e) {
					System.out.println("Pour supprimer une autre catégorie: écrivez 'oui'");
					System.out.println("Pour quitter: écrivez 'e'");
					throw new RuntimeException(e);
				}

				if (user_choice.equals("e")){
					run();
				}

			}
		}

		//Edit a category
		else if (program_number == 10) {
			System.out.println("Cette option n'est pas mise en place encore");
		}

		// Display all articles of a category
		else if (program_number == 11) {

			String exit = "";

			while (!exit.equals("e")) {

				List<Category> all_category = categoryRepository.findAll();
				System.out.printf("%-5s", "ID");
				System.out.printf("%-15s", "Catégorie");
				System.out.println();

				for (Category category : all_category) {
					System.out.printf("%-5s", category.getId());
					System.out.printf("%-15s", category.getName());
					System.out.println();
				}

				System.out.println("Choisissez l'ID de la catégorie que vous voulez consulter");

				Long selected_category_id = (long) scanner.nextInt();
				scanner.nextLine();

				System.out.println("----------------------------------------");
				System.out.printf("%-5s", "ID");
				System.out.printf("%-15s", "Brand");
				System.out.printf("%-20s", "Description");
				System.out.printf("%-7s", "Price");
				System.out.println();
				for (Article article : articleRepository.findByCategoryId(selected_category_id)) {

					System.out.printf("%-5s", article.getId());
					System.out.printf("%-15s", article.getBrand());
					System.out.printf("%-20s", article.getDescription());
					System.out.printf("%-7s", article.getPrice());

					System.out.println();
				}

				System.out.println("----------------------------------");
				System.out.println("Pour afficher les articles d'une autre catégorie: écrivez 'oui'");
				System.out.println("Pour quitter: écrivez 'e'");
				String user_choice;

				try {
					user_choice = scanner.nextLine();
				} catch (Exception e) {
					System.out.println("Pour afficher les articles d'une autre catégorie: écrivez 'oui'");
					System.out.println("Pour quitter: écrivez 'e'");
					throw new RuntimeException(e);
				}

				if (user_choice.equals("e")){
					run();
				}

			}
		}

		//Stop the program
		else if (program_number == 12){
			System.exit(0);
		}


	}

}
