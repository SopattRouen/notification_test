// server.js
const admin = require("firebase-admin");
const serviceAccount = require("./serviceAccountKey.json");

admin.initializeApp({
  credential: admin.credential.cert(serviceAccount)
});

const sendPushNotification = async (registrationToken, title, body) => {
  
  const message = {
    notification: {
      title: title,
      body: body
    },
    token: registrationToken,
    // ANDROID SPECIFIC CONFIGURATION
    android: {
      priority: "high", // <--- THIS WAKES UP THE SCREEN
      notification: {
        channelId: "high_importance_channel", // <--- MUST MATCH THE ID IN FLUTTER
        sound: "default", // Ensure sound is played
      },
    },
    // iOS SPECIFIC CONFIGURATION
    apns: {
        payload: {
            aps: {
                sound: "default", // Ensure sound is played on iOS
            },
        },
    },
  };

  try {
    const response = await admin.messaging().send(message);
    console.log("Successfully sent message:", response);
  } catch (error) {
    console.log("Error sending message:", error);
  }
};

// --- USAGE ---
const DEVICE_TOKEN_FROM_FLUTTER = "dDDp07YbQFGVgczerVbVeV:APA91bFRHK7-yeK1UXyh8NjFF1QhR5cLUbU_VZpG4u5_1SgzqTX3QXLB9myCe5lZYfTleSEiIQEuuGGr5GcMM6OOHrgDPXgYo0PwV2hH5kHxKUbJeoJ_l9c";

// Run the test
sendPushNotification(
    DEVICE_TOKEN_FROM_FLUTTER, 
    "🔔 Notification Alert", 
    "Successfully sent a push notification from Node.js!"
);