-- Isaac Treinos API - Sample Data
-- Use este arquivo para popular o banco com dados de exemplo

-- Users (Admin)
INSERT INTO USERS (EMAIL, PASSWORD, FIRST_NAME, LAST_NAME, PHONE_NUMBER, ROLE, ACTIVE, CREATED_AT, UPDATED_AT) 
VALUES ('isaac@treinos.com', '$2a$10$SIZ07.osriFkJlJ3KZ8H6OPST9/PgBkqQuzi.Ss7KIUgO2t0jKMm2', 'Isaac', 'Silva', '911234567', 'ADMIN', true, NOW(), NOW());

-- Users (Students)
INSERT INTO USERS (EMAIL, PASSWORD, FIRST_NAME, LAST_NAME, PHONE_NUMBER, ROLE, ACTIVE, CREATED_AT, UPDATED_AT) 
VALUES 
  ('joao@example.com', '$2a$10$SIZ07.osriFkJlJ3KZ8H6OPST9/PgBkqQuzi.Ss7KIUgO2t0jKMm2', 'João', 'Silva', '912345678', 'STUDENT', true, NOW(), NOW()),
  ('maria@example.com', '$2a$10$SIZ07.osriFkJlJ3KZ8H6OPST9/PgBkqQuzi.Ss7KIUgO2t0jKMm2', 'Maria', 'Santos', '913456789', 'STUDENT', true, NOW(), NOW()),
  ('pedro@example.com', '$2a$10$SIZ07.osriFkJlJ3KZ8H6OPST9/PgBkqQuzi.Ss7KIUgO2t0jKMm2', 'Pedro', 'Costa', '914567890', 'STUDENT', true, NOW(), NOW()),
  ('ana@example.com', '$2a$10$SIZ07.osriFkJlJ3KZ8H6OPST9/PgBkqQuzi.Ss7KIUgO2t0jKMm2', 'Ana', 'Oliveira', '915678901', 'STUDENT', true, NOW(), NOW());

-- Classes
INSERT INTO CLASSES (NAME, DESCRIPTION, MAX_STUDENTS, ACTIVE, CREATED_AT, UPDATED_AT) 
VALUES 
  ('Musculação Iniciante', 'Programa de musculação para iniciantes', 8, true, NOW(), NOW()),
  ('Yoga e Meditação', 'Aulas de yoga e técnicas de meditação', 8, true, NOW(), NOW()),
  ('HIIT - Alta Intensidade', 'Treino de alta intensidade', 8, true, NOW(), NOW()),
  ('Pilates Funcional', 'Pilates com foco em funcionalidade', 8, true, NOW(), NOW());

-- Class Students
INSERT INTO CLASS_STUDENTS (CLASS_ID, STUDENT_ID) 
VALUES 
  (1, 2), (1, 3), (1, 4),
  (2, 2), (2, 5),
  (3, 3), (3, 4), (3, 5),
  (4, 2), (4, 4);

-- Schedules
INSERT INTO SCHEDULES (CLASS_ID, DAY_OF_WEEK, START_TIME, END_TIME, LOCATION, ACTIVE) 
VALUES 
  (1, 'MONDAY', '08:00:00', '09:00:00', 'Sala 1', true),
  (1, 'WEDNESDAY', '08:00:00', '09:00:00', 'Sala 1', true),
  (1, 'FRIDAY', '08:00:00', '09:00:00', 'Sala 1', true),
  (2, 'TUESDAY', '10:00:00', '11:00:00', 'Sala 2', true),
  (2, 'THURSDAY', '10:00:00', '11:00:00', 'Sala 2', true),
  (3, 'MONDAY', '18:00:00', '19:00:00', 'Sala 3', true),
  (3, 'WEDNESDAY', '18:00:00', '19:00:00', 'Sala 3', true),
  (4, 'TUESDAY', '17:00:00', '18:00:00', 'Sala 4', true),
  (4, 'THURSDAY', '17:00:00', '18:00:00', 'Sala 4', true);

-- Workouts
INSERT INTO WORKOUTS (CLASS_ID, TITLE, DESCRIPTION, EXERCISES, DURATION_MINUTES, ACTIVE, CREATED_AT, UPDATED_AT) 
VALUES 
  (1, 'Peito e Tríceps', 'Trabalho de força para peito e tríceps', 'Supino, flexão, rosca tríceps', 60, true, NOW(), NOW()),
  (1, 'Costas e Bíceps', 'Trabalho de força para costas e bíceps', 'Puxada, barra, rosca bíceps', 60, true, NOW(), NOW()),
  (2, 'Flows Relaxantes', 'Sequências de yoga relaxantes', 'Asanas, pranayama', 60, true, NOW(), NOW()),
  (3, 'HIIT Core', 'Treino de alta intensidade para core', 'Burpees, mountain climbers, plank', 45, true, NOW(), NOW()),
  (4, 'Pilates com Aparelhos', 'Pilates usando reformer', 'Leg springs, magic circle', 50, true, NOW(), NOW());

-- Subscriptions
INSERT INTO SUBSCRIPTIONS (USER_ID, CLASS_ID, TYPE, MONTHLY_FEE, IS_PAID, SUBSCRIPTION_START_DATE, SUBSCRIPTION_END_DATE, LAST_PAYMENT_DATE, ACTIVE, CREATED_AT, UPDATED_AT) 
VALUES 
  (2, 1, 'MONTHLY', 50.00, true, NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), true, NOW(), NOW()),
  (2, 2, 'MONTHLY', 50.00, false, NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY), NULL, true, NOW(), NOW()),
  (3, 1, 'QUARTERLY', 140.00, true, NOW(), DATE_ADD(NOW(), INTERVAL 90 DAY), NOW(), true, NOW(), NOW()),
  (4, 3, 'MONTHLY', 55.00, false, NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY), NULL, true, NOW(), NOW()),
  (5, 2, 'ANNUAL', 500.00, true, NOW(), DATE_ADD(NOW(), INTERVAL 365 DAY), NOW(), true, NOW(), NOW());

-- Promotions
INSERT INTO PROMOTIONS (TITLE, DESCRIPTION, IMAGE_URL, START_DATE, END_DATE, ACTIVE, CREATED_AT, UPDATED_AT) 
VALUES 
  ('Desconto de Boas-vindas', 'Primeira semana com 30% de desconto', 'https://example.com/promo1.jpg', NOW(), DATE_ADD(NOW(), INTERVAL 7 DAY), true, NOW(), NOW()),
  ('Mês Grátis', 'Contrate anual e ganhe 1 mês grátis', 'https://example.com/promo2.jpg', NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY), true, NOW(), NOW()),
  ('Referência', 'Convide um amigo e ganhe 2 sessões grátis', 'https://example.com/promo3.jpg', NOW(), DATE_ADD(NOW(), INTERVAL 60 DAY), true, NOW(), NOW());

-- Messages
INSERT INTO MESSAGES (SENDER_ID, CLASS_ID, CONTENT, SENT_AT) 
VALUES 
  (2, 1, 'Olá a todos! Vejo vocês segunda na aula', NOW()),
  (3, 1, 'Ótimo! Não vejo a hora', NOW()),
  (1, 1, 'Lembrem-se de trazer toalha e água', NOW()),
  (2, 1, 'Combinado!', NOW());

-- Payments
INSERT INTO PAYMENTS (SUBSCRIPTION_ID, AMOUNT, STATUS, STRIPE_PAYMENT_INTENT_ID, CREATED_AT, UPDATED_AT, COMPLETED_AT) 
VALUES 
  (1, 50.00, 'COMPLETED', 'pi_test_123456', NOW(), NOW(), NOW()),
  (3, 140.00, 'COMPLETED', 'pi_test_234567', NOW(), NOW(), NOW()),
  (5, 500.00, 'COMPLETED', 'pi_test_345678', NOW(), NOW(), NOW());

-- Referrals
INSERT INTO REFERRALS (REFERRER_ID, INVITEE_EMAIL, INVITEE_NAME, STATUS, CREATED_AT, UPDATED_AT) 
VALUES 
  (2, 'carlos@example.com', 'Carlos Silva', 'PENDING', NOW(), NOW()),
  (3, 'lucia@example.com', 'Lucia Costa', 'PENDING', NOW(), NOW()),
  (4, 'bruno@example.com', 'Bruno Santos', 'ACCEPTED', NOW(), NOW());

-- Notas sobre dados de test:
-- Senha padrão: password (criptografada com bcrypt)
-- Admin email: isaac@treinos.com
-- Admin password: password

-- Para gerar uma senha criptografada em bcrypt:
-- Visite: https://www.bcryptcalculator.com/
-- Use o hash gerado no valor do INSERT
