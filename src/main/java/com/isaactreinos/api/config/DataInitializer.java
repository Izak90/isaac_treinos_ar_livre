package com.isaactreinos.api.config;

import com.isaactreinos.api.model.User;
import com.isaactreinos.api.model.UserRole;
import com.isaactreinos.api.model.Class;
import com.isaactreinos.api.model.Schedule;
import com.isaactreinos.api.model.Workout;
import com.isaactreinos.api.model.Subscription;
import com.isaactreinos.api.model.SubscriptionType;
import com.isaactreinos.api.model.Promotion;
import com.isaactreinos.api.model.Message;
import com.isaactreinos.api.model.Payment;
import com.isaactreinos.api.model.PaymentStatus;
import com.isaactreinos.api.model.Referral;
import com.isaactreinos.api.model.ReferralStatus;
import com.isaactreinos.api.repository.*;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Configuration
public class DataInitializer {

    @Bean
    public ApplicationRunner initializeDatabase(
            UserRepository userRepository,
            ClassRepository classRepository,
            ScheduleRepository scheduleRepository,
            WorkoutRepository workoutRepository,
            SubscriptionRepository subscriptionRepository,
            PromotionRepository promotionRepository,
            MessageRepository messageRepository,
            PaymentRepository paymentRepository,
            ReferralRepository referralRepository,
            PasswordEncoder passwordEncoder) {
        
        return args -> {
            // Only initialize if database is empty
            if (userRepository.count() > 0) {
                return;
            }

            // Create Admin User
            User adminUser = User.builder()
                    .email("isaac@treinos.com")
                    .password(passwordEncoder.encode("password"))
                    .firstName("Isaac")
                    .lastName("Silva")
                    .phoneNumber("911234567")
                    .role(UserRole.ADMIN)
                    .active(true)
                    .build();
            adminUser = userRepository.save(adminUser);

            // Create Student Users
            User student1 = User.builder()
                    .email("joao@example.com")
                    .password(passwordEncoder.encode("password"))
                    .firstName("João")
                    .lastName("Silva")
                    .phoneNumber("912345678")
                    .role(UserRole.STUDENT)
                    .active(true)
                    .build();
            student1 = userRepository.save(student1);

            User student2 = User.builder()
                    .email("maria@example.com")
                    .password(passwordEncoder.encode("password"))
                    .firstName("Maria")
                    .lastName("Santos")
                    .phoneNumber("913456789")
                    .role(UserRole.STUDENT)
                    .active(true)
                    .build();
            student2 = userRepository.save(student2);

            User student3 = User.builder()
                    .email("pedro@example.com")
                    .password(passwordEncoder.encode("password"))
                    .firstName("Pedro")
                    .lastName("Costa")
                    .phoneNumber("914567890")
                    .role(UserRole.STUDENT)
                    .active(true)
                    .build();
            student3 = userRepository.save(student3);

            User student4 = User.builder()
                    .email("ana@example.com")
                    .password(passwordEncoder.encode("password"))
                    .firstName("Ana")
                    .lastName("Oliveira")
                    .phoneNumber("915678901")
                    .role(UserRole.STUDENT)
                    .active(true)
                    .build();
            student4 = userRepository.save(student4);

            // Create Classes
            Class class1 = Class.builder()
                    .name("Musculação Iniciante")
                    .description("Programa de musculação para iniciantes")
                    .maxStudents(8)
                    .active(true)
                    .build();
            class1 = classRepository.save(class1);

            Class class2 = Class.builder()
                    .name("Yoga e Meditação")
                    .description("Aulas de yoga e técnicas de meditação")
                    .maxStudents(8)
                    .active(true)
                    .build();
            class2 = classRepository.save(class2);

            Class class3 = Class.builder()
                    .name("HIIT - Alta Intensidade")
                    .description("Treino de alta intensidade")
                    .maxStudents(8)
                    .active(true)
                    .build();
            class3 = classRepository.save(class3);

            Class class4 = Class.builder()
                    .name("Pilates Funcional")
                    .description("Pilates com foco em funcionalidade")
                    .maxStudents(8)
                    .active(true)
                    .build();
            class4 = classRepository.save(class4);

            // Add students to classes
            class1.getStudents().addAll(java.util.Set.of(student1, student2, student3));
            class2.getStudents().addAll(java.util.Set.of(student1, student4));
            class3.getStudents().addAll(java.util.Set.of(student2, student3, student4));
            class4.getStudents().addAll(java.util.Set.of(student1, student3));
            
            classRepository.save(class1);
            classRepository.save(class2);
            classRepository.save(class3);
            classRepository.save(class4);

            // Create Schedules
            scheduleRepository.save(Schedule.builder()
                    .classEntity(class1)
                    .dayOfWeek(DayOfWeek.MONDAY)
                    .startTime(LocalTime.of(8, 0))
                    .endTime(LocalTime.of(9, 0))
                    .location("Sala 1")
                    .active(true)
                    .build());

            scheduleRepository.save(Schedule.builder()
                    .classEntity(class1)
                    .dayOfWeek(DayOfWeek.WEDNESDAY)
                    .startTime(LocalTime.of(8, 0))
                    .endTime(LocalTime.of(9, 0))
                    .location("Sala 1")
                    .active(true)
                    .build());

            scheduleRepository.save(Schedule.builder()
                    .classEntity(class1)
                    .dayOfWeek(DayOfWeek.FRIDAY)
                    .startTime(LocalTime.of(8, 0))
                    .endTime(LocalTime.of(9, 0))
                    .location("Sala 1")
                    .active(true)
                    .build());

            scheduleRepository.save(Schedule.builder()
                    .classEntity(class2)
                    .dayOfWeek(DayOfWeek.TUESDAY)
                    .startTime(LocalTime.of(10, 0))
                    .endTime(LocalTime.of(11, 0))
                    .location("Sala 2")
                    .active(true)
                    .build());

            scheduleRepository.save(Schedule.builder()
                    .classEntity(class2)
                    .dayOfWeek(DayOfWeek.THURSDAY)
                    .startTime(LocalTime.of(10, 0))
                    .endTime(LocalTime.of(11, 0))
                    .location("Sala 2")
                    .active(true)
                    .build());

            scheduleRepository.save(Schedule.builder()
                    .classEntity(class3)
                    .dayOfWeek(DayOfWeek.MONDAY)
                    .startTime(LocalTime.of(18, 0))
                    .endTime(LocalTime.of(19, 0))
                    .location("Sala 3")
                    .active(true)
                    .build());

            scheduleRepository.save(Schedule.builder()
                    .classEntity(class3)
                    .dayOfWeek(DayOfWeek.WEDNESDAY)
                    .startTime(LocalTime.of(18, 0))
                    .endTime(LocalTime.of(19, 0))
                    .location("Sala 3")
                    .active(true)
                    .build());

            scheduleRepository.save(Schedule.builder()
                    .classEntity(class4)
                    .dayOfWeek(DayOfWeek.TUESDAY)
                    .startTime(LocalTime.of(17, 0))
                    .endTime(LocalTime.of(18, 0))
                    .location("Sala 4")
                    .active(true)
                    .build());

            scheduleRepository.save(Schedule.builder()
                    .classEntity(class4)
                    .dayOfWeek(DayOfWeek.THURSDAY)
                    .startTime(LocalTime.of(17, 0))
                    .endTime(LocalTime.of(18, 0))
                    .location("Sala 4")
                    .active(true)
                    .build());

            // Create Workouts
            workoutRepository.save(Workout.builder()
                    .classEntity(class1)
                    .title("Peito e Tríceps")
                    .description("Trabalho de força para peito e tríceps")
                    .exercises("Supino, flexão, rosca tríceps")
                    .durationMinutes(60)
                    .active(true)
                    .build());

            workoutRepository.save(Workout.builder()
                    .classEntity(class1)
                    .title("Costas e Bíceps")
                    .description("Trabalho de força para costas e bíceps")
                    .exercises("Puxada, barra, rosca bíceps")
                    .durationMinutes(60)
                    .active(true)
                    .build());

            workoutRepository.save(Workout.builder()
                    .classEntity(class2)
                    .title("Flows Relaxantes")
                    .description("Sequências de yoga relaxantes")
                    .exercises("Asanas, pranayama")
                    .durationMinutes(60)
                    .active(true)
                    .build());

            workoutRepository.save(Workout.builder()
                    .classEntity(class3)
                    .title("HIIT Core")
                    .description("Treino de alta intensidade para core")
                    .exercises("Burpees, mountain climbers, plank")
                    .durationMinutes(45)
                    .active(true)
                    .build());

            workoutRepository.save(Workout.builder()
                    .classEntity(class4)
                    .title("Pilates com Aparelhos")
                    .description("Pilates usando reformer")
                    .exercises("Leg springs, magic circle")
                    .durationMinutes(50)
                    .active(true)
                    .build());

            // Create Subscriptions
            Subscription sub1 = Subscription.builder()
                    .student(student1)
                    .classEntity(class1)
                    .type(SubscriptionType.MONTHLY)
                    .monthlyFee(50.00)
                    .isPaid(true)
                    .subscriptionStartDate(LocalDateTime.now())
                    .subscriptionEndDate(LocalDateTime.now().plusDays(30))
                    .lastPaymentDate(LocalDateTime.now())
                    .active(true)
                    .build();
            sub1 = subscriptionRepository.save(sub1);

            Subscription sub2 = Subscription.builder()
                    .student(student1)
                    .classEntity(class2)
                    .type(SubscriptionType.MONTHLY)
                    .monthlyFee(50.00)
                    .isPaid(false)
                    .subscriptionStartDate(LocalDateTime.now())
                    .subscriptionEndDate(LocalDateTime.now().plusDays(30))
                    .active(true)
                    .build();
            sub2 = subscriptionRepository.save(sub2);

            Subscription sub3 = Subscription.builder()
                    .student(student2)
                    .classEntity(class1)
                    .type(SubscriptionType.QUARTERLY)
                    .monthlyFee(140.00)
                    .isPaid(true)
                    .subscriptionStartDate(LocalDateTime.now())
                    .subscriptionEndDate(LocalDateTime.now().plusDays(90))
                    .lastPaymentDate(LocalDateTime.now())
                    .active(true)
                    .build();
            sub3 = subscriptionRepository.save(sub3);

            Subscription sub4 = Subscription.builder()
                    .student(student3)
                    .classEntity(class3)
                    .type(SubscriptionType.MONTHLY)
                    .monthlyFee(55.00)
                    .isPaid(false)
                    .subscriptionStartDate(LocalDateTime.now())
                    .subscriptionEndDate(LocalDateTime.now().plusDays(30))
                    .active(true)
                    .build();
            sub4 = subscriptionRepository.save(sub4);

            Subscription sub5 = Subscription.builder()
                    .student(student4)
                    .classEntity(class2)
                    .type(SubscriptionType.ANNUAL)
                    .monthlyFee(500.00)
                    .isPaid(true)
                    .subscriptionStartDate(LocalDateTime.now())
                    .subscriptionEndDate(LocalDateTime.now().plusDays(365))
                    .lastPaymentDate(LocalDateTime.now())
                    .active(true)
                    .build();
            sub5 = subscriptionRepository.save(sub5);

            // Create Promotions
            promotionRepository.save(Promotion.builder()
                    .title("Desconto de Boas-vindas")
                    .description("Primeira semana com 30% de desconto")
                    .imageUrl("https://example.com/promo1.jpg")
                    .startDate(LocalDateTime.now())
                    .endDate(LocalDateTime.now().plusDays(7))
                    .active(true)
                    .build());

            promotionRepository.save(Promotion.builder()
                    .title("Mês Grátis")
                    .description("Contrate anual e ganhe 1 mês grátis")
                    .imageUrl("https://example.com/promo2.jpg")
                    .startDate(LocalDateTime.now())
                    .endDate(LocalDateTime.now().plusDays(30))
                    .active(true)
                    .build());

            promotionRepository.save(Promotion.builder()
                    .title("Referência")
                    .description("Convide um amigo e ganhe 2 sessões grátis")
                    .imageUrl("https://example.com/promo3.jpg")
                    .startDate(LocalDateTime.now())
                    .endDate(LocalDateTime.now().plusDays(60))
                    .active(true)
                    .build());

            // Create Messages
            messageRepository.save(Message.builder()
                    .sender(student1)
                    .classEntity(class1)
                    .content("Olá a todos! Vejo vocês segunda na aula")
                    .sentAt(LocalDateTime.now())
                    .build());

            messageRepository.save(Message.builder()
                    .sender(student2)
                    .classEntity(class1)
                    .content("Ótimo! Não vejo a hora")
                    .sentAt(LocalDateTime.now())
                    .build());

            messageRepository.save(Message.builder()
                    .sender(adminUser)
                    .classEntity(class1)
                    .content("Lembrem-se de trazer toalha e água")
                    .sentAt(LocalDateTime.now())
                    .build());

            messageRepository.save(Message.builder()
                    .sender(student1)
                    .classEntity(class1)
                    .content("Combinado!")
                    .sentAt(LocalDateTime.now())
                    .build());

            // Create Payments
            paymentRepository.save(Payment.builder()
                    .subscription(sub1)
                    .amount(50.00)
                    .status(PaymentStatus.COMPLETED)
                    .stripePaymentIntentId("pi_test_123456")
                    .completedAt(LocalDateTime.now())
                    .build());

            paymentRepository.save(Payment.builder()
                    .subscription(sub3)
                    .amount(140.00)
                    .status(PaymentStatus.COMPLETED)
                    .stripePaymentIntentId("pi_test_234567")
                    .completedAt(LocalDateTime.now())
                    .build());

            paymentRepository.save(Payment.builder()
                    .subscription(sub5)
                    .amount(500.00)
                    .status(PaymentStatus.COMPLETED)
                    .stripePaymentIntentId("pi_test_345678")
                    .completedAt(LocalDateTime.now())
                    .build());

            // Create Referrals
            referralRepository.save(Referral.builder()
                    .referrer(student1)
                    .inviteeEmail("carlos@example.com")
                    .inviteeName("Carlos Silva")
                    .status(ReferralStatus.PENDING)
                    .build());

            referralRepository.save(Referral.builder()
                    .referrer(student2)
                    .inviteeEmail("lucia@example.com")
                    .inviteeName("Lucia Costa")
                    .status(ReferralStatus.PENDING)
                    .build());

            referralRepository.save(Referral.builder()
                    .referrer(student3)
                    .inviteeEmail("bruno@example.com")
                    .inviteeName("Bruno Santos")
                    .status(ReferralStatus.ACCEPTED)
                    .build());
        };
    }
}
