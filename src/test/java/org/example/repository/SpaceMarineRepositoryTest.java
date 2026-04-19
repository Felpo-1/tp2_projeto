package org.example.repository;

import org.example.model.SpaceMarine;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.envers.repository.support.EnversRevisionRepositoryFactoryBean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.history.Revision;
import org.springframework.data.history.Revisions;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@EnableJpaRepositories(repositoryFactoryBeanClass = EnversRevisionRepositoryFactoryBean.class)
public class SpaceMarineRepositoryTest {

    @Autowired
    private SpaceMarineRepository repository;

    @Test
    public void testHistoryTracking() {
        // 1. Criar
        SpaceMarine marine = new SpaceMarine("Titus", "Ultramarines", "Captain");
        marine = repository.saveAndFlush(marine);
        Long id = marine.getId();

        // 2. Modificar
        marine.setRank("Lieutenant");
        repository.saveAndFlush(marine);

        // 3. Deletar
        repository.delete(marine);
        repository.flush();

        // Verificar histórico (3 revisões)
        Revisions<Integer, SpaceMarine> revisions = repository.findRevisions(id);
        assertThat(revisions.getContent()).hasSize(3);

        Revision<Integer, SpaceMarine> rev1 = revisions.getContent().get(0);
        assertThat(rev1.getEntity().getRank()).isEqualTo("Captain");

        Revision<Integer, SpaceMarine> rev2 = revisions.getContent().get(1);
        assertThat(rev2.getEntity().getRank()).isEqualTo("Lieutenant");
    }
}
