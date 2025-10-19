# Quiz API Examples

## API Endpoints

### 1. Create Question
**POST** `/api/questions`

#### Headers
```
Content-Type: application/json
User-Id: 1
```

#### Example 1: Multiple Choice Question
```json
{
  "question_text": "What is the correct pronunciation of 'schedule'?",
  "question_type": "multiple_choice",
  "options": [
    {
      "option_text": "/ˈʃedjuːl/",
      "is_correct": true
    },
    {
      "option_text": "/ˈskedjuːl/",
      "is_correct": true
    },
    {
      "option_text": "/ˈʃɛdʒuːl/",
      "is_correct": false
    }
  ],
  "explanation": "Both British and American pronunciations are correct",
  "tags": ["pronunciation", "vocabulary"],
  "difficulty": "medium"
}
```

#### Example 2: Pronunciation Question
```json
{
  "question_text": "Pronounce the word 'through'",
  "question_type": "pronunciation",
  "correct_answer": "/θruː/",
  "explanation": "The 'th' sound is voiceless and the 'ough' is pronounced as /uː/",
  "tags": ["pronunciation", "phonetics"],
  "difficulty": "hard"
}
```

#### Example 3: Fill in the Blank Question
```json
{
  "question_text": "I _____ to the store yesterday.",
  "question_type": "fill_in_the_blank",
  "correct_answer": "went",
  "explanation": "Past tense of 'go' is 'went'",
  "tags": ["grammar", "past-tense"],
  "difficulty": "easy"
}
```

### 2. Get User Questions
**GET** `/api/questions`

#### Headers
```
User-Id: 1
```

### 3. Get Question by ID
**GET** `/api/questions/{questionId}`

#### Headers
```
User-Id: 1
```

### 4. Update Question
**PUT** `/api/questions/{questionId}`

#### Headers
```
Content-Type: application/json
User-Id: 1
```

#### Example 1: Update Question Text and Difficulty
```json
{
  "question_text": "What is the correct pronunciation of 'schedule' in American English?",
  "difficulty": "easy"
}
```

#### Example 2: Update Question Type and Options
```json
{
  "question_type": "multiple_choice",
  "options": [
    {
      "option_text": "/ˈskedjuːl/ (American)",
      "is_correct": true
    },
    {
      "option_text": "/ˈʃedjuːl/ (British)",
      "is_correct": false
    },
    {
      "option_text": "/ˈʃɛdʒuːl/",
      "is_correct": false
    }
  ],
  "explanation": "In American English, 'schedule' is typically pronounced with /sk/ sound"
}
```

#### Example 3: Update All Fields
```json
{
  "question_text": "How do you pronounce 'water' in American English?",
  "question_type": "pronunciation",
  "correct_answer": "/ˈwɔːtər/",
  "explanation": "The 't' in 'water' is often pronounced as a flap /ɾ/ in American English",
  "tags": ["pronunciation", "american-english", "phonetics"],
  "difficulty": "medium"
}
```

## Response Format

### Success Response (201 Created for POST, 200 OK for PUT)
```json
{
  "question_id": "1",
  "question_text": "What is the correct pronunciation of 'schedule'?",
  "question_type": "multiple_choice",
  "options": [
    {
      "option_text": "/ˈʃedjuːl/",
      "is_correct": true
    },
    {
      "option_text": "/ˈskedjuːl/",
      "is_correct": true
    }
  ],
  "correct_answer": null,
  "explanation": "Both British and American pronunciations are correct",
  "tags": ["pronunciation", "vocabulary"],
  "difficulty": "medium",
  "created_at": "2024-01-15T10:30:00"
}
```

### Error Response (400 Bad Request)
```json
{
  "message": "Question text is required",
  "status": 400,
  "timestamp": "2024-01-15T10:30:00"
}
```

### Error Response (401 Unauthorized)
```json
{
  "message": "User not found",
  "status": 401,
  "timestamp": "2024-01-15T10:30:00"
}
```

### Error Response (404 Not Found)
```json
{
  "message": "Question not found or access denied",
  "status": 404,
  "timestamp": "2024-01-15T10:30:00"
}
```

## Features Implemented

✅ **All Required Fields**: question_text, question_type with validation  
✅ **Input Validation**: Comprehensive validation for all fields  
✅ **Database Storage**: Questions linked to user accounts  
✅ **Success Response**: Returns question with 201 status  
✅ **Error Handling**: 400 for invalid data, 401 for unauthorized  
✅ **Multiple Choice Support**: Options with correct/incorrect flags  
✅ **Multiple Question Types**: multiple_choice, pronunciation, fill_in_the_blank  
✅ **Performance**: Optimized for <1s response time  
✅ **Question Updates**: Full CRUD operations with partial updates  
✅ **Ownership Validation**: Users can only edit their own questions  
✅ **Additional Features**: Tags, difficulty levels, explanations

## Database Access

H2 Console: http://localhost:8080/h2-console
- URL: jdbc:h2:mem:testdb
- Username: sa
- Password: password
