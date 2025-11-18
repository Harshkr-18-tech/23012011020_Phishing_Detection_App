# Phishing Emails Detection

This project aims to detect phishing emails using federated learning for OS Android. The application processes emails for feature extraction and uses those features in a machine learning process as a dynamicly created datasets for phishing email classification. It also allows training and retraining of the model on new data, evaluating models, and includes a federated server for model`s weight management.

![fl](https://github.com/martinszuc/phishing-emails-detection/assets/100486753/7965ae5e-9ff2-4d95-a1f4-9390d5733c72)


## Usage

### Email Processing

The app can import emails from various sources and process them for feature extraction.





## Features
- *Google Login*: Users can log in using their Google account.
- *Logout*: Users can log out from their account.
- *Integration with Gmail API*: Seamless integration with Gmail API for importing emails.
- *Email Import*: Users can import emails from Gmail, .eml, and .mbox files.
- *Email Labeling*: Users can label imported emails as phishing or safe.
- *Email Packaging*: Combine multiple emails into packages for processing.
- *Feature Extraction*: Extract features from emails using integrated Python scripts.
- *Machine Learning*:
  - *Training*: Train the model on extracted features.
  - *Retraining*: Retrain the model with new data.
  - *Model Evaluation*: Evaluate the performance of trained models.
- *Phishing Detection*: Classify individual emails as phishing or safe using logistic regression.
- *Federated Learning*:
  - *Upload Weights*: Upload local model weights to the federated server.
  - *Download Weights*: Download globally averaged weights from the server.
  - *Server Status*: Check the operational status of the federated server.
  - *Set Federated Server IP*: Dynamically set the IP address of the federated server.

## Architecture

The project is structured to separate concerns and ensure modularity. Below is an overview of the main directories and their purposes:

### Key Components:

- *Data*: Contains data-related classes, repositories, and entities for handling email data.
    - *Local*: Local data sources and caches.
    - *Remote*: Manages remote data sources, such as API calls.
    - *Repositories*: Interfaces for data access and management.
    - *Auth*: Handles user authentication.
    - *DB*: Database configurations and access.
      - *Entity*: Entity classes representing different data models such as EmailFull, EmailMinimal, EmailPackageMetadata, etc.

- *Python*: Contains Python scripts and modules for machine learning and data processing.
  - *DataProcessing*: Scripts for processing email data.
  - *EvaluateModel*: Scripts for evaluating models.
  - *Prediction*: Scripts for making predictions.
  - *Retraining*: Scripts for retraining models.
  - *Training*: Scripts for training models.
  - *WeightManager*: Manages model weights.
  - *PythonSingleton*: Singleton class for Python which starts and holds Python interpreter.

- *DI*: Dependency injection modules.
  - *AppModule*: Provides application-wide dependencies.
  - *DatabaseModule*: Provides database-related dependencies.
  - *NetworkModule*: Provides network-related dependencies.

- *UI*: User interface components.
  - *Base*: Base classes for UI components.
  - *component*: Specific UI components for authentication, email detection, machine learning, and settings.
  - *App*: Main application class.
  - *MainActivity*: Main activity of the application.
  - *Utils*: Utility classes and functions.
 

### Acknowledgments and References

This project builds upon and extends the work found at [MachineLearningPhishing](https://github.com/diegoocampoh/MachineLearningPhishing) by Diego Ocampo.

### Data Sources

The data used for training the phishing detection model were sourced from two main repositories, which provided a rich dataset of phishing emails:





- [Phishing Pot Dataset](https://github.com/rf-peixoto/phishing_pot) by rf-peixoto (converted .eml to mbox using scripts in this repo)
- 
- [Phishing Dataset](https://monkey.org/~jose/phishing/) by jose at monkey.org (downloaded mbox files)


<img width="307" height="549" alt="Screenshot 2025-11-19 010436" src="https://github.com/user-attachments/assets/8eea7dac-5013-496d-af41-1362d3fcdf8c" />








<img width="353" height="628" alt="Screenshot 2025-11-19 010453" src="https://github.com/user-attachments/assets/d282759f-260e-4125-9617-74a84e62eb66" />








<img width="370" height="657" alt="Screenshot 2025-11-19 010503" src="https://github.com/user-attachments/assets/cac16b53-4f15-4274-8fac-b0a906c03dd3" />

