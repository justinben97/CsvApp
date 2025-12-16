package esg.exercise.csvApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class CsvAppApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(CsvAppApplication.class, args);

		// Check if a directory path was provided as command line argument
		if (args.length > 0) {
			String directoryPath = args[0];
			CsvFileProcessor processor = context.getBean(CsvFileProcessor.class);
			processor.processDirectory(directoryPath);

			// Exit after processing
			System.exit(0);
		}
	}

}
