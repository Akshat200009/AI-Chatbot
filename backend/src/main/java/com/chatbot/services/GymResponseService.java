package com.chatbot.services;

import org.springframework.stereotype.Service;

@Service
public class GymResponseService {

    public String generateResponse(String message) {

        message = message.toLowerCase();

        if(message.contains("chest")) {
            return "Best chest workouts: Bench press, incline dumbbell press, pushups.";
        }

        if(message.contains("legs")) {
            return "Best leg workouts: Squats, lunges, leg press.";
        }

        if(message.contains("shoulder")) {
            return "Best shoulder workouts: Overhead press, lateral raises, face pulls.";
        }

        if(message.contains("abs")) {
            return "Best abs workouts: Plank, crunches, leg raises.";
        }

        if(message.contains("back")) {
            return "Best back workouts: Lats Pull Down, Hyper Extension, Sitted Cable Row.";
        }

        if(message.contains("cardio")) {
            return "Best cardio workouts: Treadmill, Jumping Jacks, Mountain Climbing";
        }

        


        return "Please ask about workouts like chest, legs, shoulders, back or abs.";
    }
}