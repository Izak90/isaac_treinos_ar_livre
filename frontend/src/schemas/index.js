import { z } from 'zod'

export const LoginSchema = z.object({
  email: z.string().email('Email inválido'),
  password: z.string().min(6, 'Password mínimo 6 caracteres')
})

export const UserSchema = z.object({
  id: z.number(),
  email: z.string().email(),
  name: z.string().min(1),
  role: z.enum(['ROLE_ADMIN', 'ROLE_INSTRUCTOR', 'ROLE_USER']),
  avatar: z.string().optional()
})

export const ClassSchema = z.object({
  id: z.number(),
  name: z.string().min(3),
  description: z.string().optional(),
  instructorId: z.number(),
  instructorName: z.string(),
  capacity: z.number().min(1),
  availableSlots: z.number(),
  price: z.number().min(0),
  schedule: z.array(z.object({
    id: z.number(),
    dayOfWeek: z.string(),
    startTime: z.string(),
    endTime: z.string()
  }))
})

export const SubscriptionSchema = z.object({
  id: z.number(),
  userId: z.number(),
  classId: z.number(),
  className: z.string(),
  instructorName: z.string(),
  enrolledDate: z.string(),
  startDate: z.string(),
  status: z.enum(['ACTIVE', 'COMPLETED', 'CANCELLED'])
})

export const PaymentSchema = z.object({
  id: z.number(),
  userId: z.number(),
  amount: z.number().min(0),
  currency: z.string().default('EUR'),
  status: z.enum(['PENDING', 'COMPLETED', 'FAILED', 'REFUNDED']),
  paymentMethod: z.string(),
  createdAt: z.string(),
  description: z.string().optional()
})
