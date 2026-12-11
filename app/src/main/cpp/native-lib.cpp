
#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_qtrungfile_panel_MainActivity_getNativeStatus(
        JNIEnv* env,
        jobject /* this */) {

    std::string status = "Native diagnostics ready";

    return env->NewStringUTF(status.c_str());
}
