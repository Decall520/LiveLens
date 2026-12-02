# LiveLens Architecture

Android: Kotlin, Jetpack Compose, local-first AI. Backend: planned Python/FastAPI cloud AI gateway.

Local OCR, translation, tracking and rendering stay on-device where supported. The AI dispatcher selects local or cloud processing; API credentials remain on the server. Cloud usage is opt-in and subject to network availability.
