package com.taskmanager.config;

import com.taskmanager.model.Card;
import com.taskmanager.model.ColumnEntity;
import com.taskmanager.repository.CardRepository;
import com.taskmanager.repository.ColumnRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ColumnRepository columnRepository;

    @Autowired
    private CardRepository cardRepository;

    @Override
    public void run(String... args) throws Exception {
        if (columnRepository.count() == 0) {
            ColumnEntity col1 = new ColumnEntity();
            col1.setTitle("Backlog");
            col1.setColor("#7c6af7");
            col1 = columnRepository.save(col1);

            ColumnEntity col2 = new ColumnEntity();
            col2.setTitle("In Progress");
            col2.setColor("#f5a623");
            col2 = columnRepository.save(col2);

            ColumnEntity col3 = new ColumnEntity();
            col3.setTitle("In Review");
            col3.setColor("#4da6ff");
            col3 = columnRepository.save(col3);

            ColumnEntity col4 = new ColumnEntity();
            col4.setTitle("Done");
            col4.setColor("#3dd68c");
            col4 = columnRepository.save(col4);

            // Add some sample cards
            Card card1 = new Card();
            card1.setColId(col1.getId());
            card1.setTitle("Design new landing page hero section");
            card1.setDescription("Redesign the hero with updated brand colors and typography");
            card1.setLabels(Arrays.asList("design"));
            card1.setPriority("high");
            card1.setDue(LocalDate.now().plusDays(5));
            card1.setAssignee("AJ");
            card1.setAssigneeColor("#7c6af7");
            card1.setChecklist("[{\"id\":\"c1\",\"text\":\"Wireframes\",\"done\":true},{\"id\":\"c2\",\"text\":\"High-fidelity mockup\",\"done\":false},{\"id\":\"c3\",\"text\":\"Responsive variants\",\"done\":false}]");
            card1.setComments("[]");
            card1.setCreatedAt(LocalDateTime.now().minusDays(3));
            cardRepository.save(card1);

            Card card2 = new Card();
            card2.setColId(col1.getId());
            card2.setTitle("Fix login page timeout bug");
            card2.setDescription("Sessions expire too quickly on slow connections");
            card2.setLabels(Arrays.asList("bug"));
            card2.setPriority("urgent");
            card2.setDue(LocalDate.now().minusDays(1));
            card2.setAssignee("MK");
            card2.setAssigneeColor("#f06292");
            card2.setChecklist("[{\"id\":\"c4\",\"text\":\"Reproduce bug\",\"done\":true},{\"id\":\"c5\",\"text\":\"Find root cause\",\"done\":true},{\"id\":\"c6\",\"text\":\"Fix & test\",\"done\":false}]");
            card2.setComments("[]");
            card2.setCreatedAt(LocalDateTime.now().minusDays(1));
            cardRepository.save(card2);

            // Add more cards as needed
        }
    }
}