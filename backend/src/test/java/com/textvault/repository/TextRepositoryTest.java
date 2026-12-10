// package com.textvault.repository;

// import com.textvault.model.Text;
// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// // Spring Boot 4's new package path
// import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
// // import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
// import static org.assertj.core.api.Assertions.assertThat;

// @DataJpaTest
// // Explicitly use H2, overriding the default replacement behavior (usually not needed, @DataJpaTest defaults to this)
// // @AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
// class TextRepositoryTest {

//     @Autowired
//     private TextRepository repository;

//     @Test
//     void shouldSaveAndRetrieveText() {
//         Text text = repository.save(
//                 new Text("Learning integration testing")
//         );

//         assertThat(text.getId()).isNotNull();

//         Text saved = repository.findById(text.getId())
//                 .orElseThrow();

//         assertThat(saved.getContent())
//                 .isEqualTo("Learning integration testing");
//     }
// }



package com.textvault.repository;
import com.textvault.TestcontainersConfiguration;
import com.textvault.model.Text;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest; // New package path
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
// Testcontainers 2.x new package path and class name
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace =  AutoConfigureTestDatabase.Replace.NONE) // Critical: disable data source replacement
@Testcontainers
@Import(TestcontainersConfiguration.class) 

class TextRepositoryTest {

    @Container
    @ServiceConnection // Spring Boot automatically configures the data source
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18-alpine");

    @Autowired
    private TextRepository repository;

    @Test
    void shouldSaveAndRetrieveText() {
        Text text = repository.save(
                new Text("Learning integration testing")
        );

        assertThat(text.getId()).isNotNull();

        Text saved = repository.findById(text.getId())
                .orElseThrow();

        assertThat(saved.getContent())
                .isEqualTo("Learning integration testing");
    }
}