package okio;

import defpackage.f51;
import defpackage.k61;
import defpackage.lv0;
import defpackage.sl;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes2.dex */
public final class _JvmPlatformKt {
    public static final byte[] asUtf8ToByteArray(String str) {
        k61.e(str, "<this>");
        byte[] bytes = str.getBytes(sl.b);
        k61.d(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final ReentrantLock newLock() {
        return new ReentrantLock();
    }

    public static final String toUtf8String(byte[] bArr) {
        k61.e(bArr, "<this>");
        return new String(bArr, sl.b);
    }

    public static final <T> T withLock(ReentrantLock reentrantLock, lv0 lv0Var) {
        k61.e(reentrantLock, "<this>");
        k61.e(lv0Var, "action");
        reentrantLock.lock();
        try {
            return (T) lv0Var.invoke();
        } finally {
            f51.b(1);
            reentrantLock.unlock();
            f51.a(1);
        }
    }
}
