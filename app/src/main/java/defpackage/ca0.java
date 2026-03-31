package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ca0 extends IOException {
    public /* synthetic */ ca0(String str, Throwable th, int i, qc0 qc0Var) {
        this(str, (i & 2) != 0 ? null : th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca0(String str, Throwable th) {
        super(str, th);
        k61.e(str, "message");
    }
}
