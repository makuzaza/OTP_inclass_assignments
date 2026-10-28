FROM eclipse-temurin:21-jdk

WORKDIR /app

RUN apt-get update && apt-get install -y \
    libx11-6 libxext6 libxrender1 libxtst6 libxi6 libgtk-3-0 mesa-utils wget unzip \
    fonts-noto-cjk fonts-noto-cjk-extra fonts-noto fonts-noto-extra fontconfig \
    && fc-cache -fv \
    && mkdir -p ${JAVA_HOME}/lib/fonts \
    && find /usr/share/fonts -type f \( -name "*.otf" -o -name "*.ttf" -o -name "*.ttc" \) \
       -exec cp {} ${JAVA_HOME}/lib/fonts/ \; \
    && rm -rf /var/lib/apt/lists/*

RUN wget -q -O /opt/java/openjdk/lib/fonts/NotoSansJP.otf \
    "https://github.com/notofonts/noto-cjk/raw/main/Sans/SubsetOTF/JP/NotoSansJP-Regular.otf"

RUN mkdir -p /javafx-sdk \
    && wget -O javafx.zip https://download2.gluonhq.com/openjfx/21/openjfx-21_linux-x64_bin-sdk.zip \
    && unzip javafx.zip -d /javafx-sdk \
    && mv /javafx-sdk/javafx-sdk-21/lib /javafx-sdk/lib \
    && rm -rf /javafx-sdk/javafx-sdk-21 javafx.zip

COPY target/OTP2_inclass2_assignment_GUI_Localization_Maria_Kuznetsova-1.0-SNAPSHOT.jar app.jar

ENV DISPLAY=host.docker.internal:0.0

CMD ["java", \
     "--module-path", "/javafx-sdk/lib", \
     "--add-modules", "javafx.controls,javafx.fxml", \
     "-Dprism.order=sw", \
     "-Dprism.fontdir=/usr/share/fonts", \
     "-Ddb.host=host.docker.internal", \
     "-jar", "app.jar"]
