package defpackage;

import android.content.Intent;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class hq1 {
    public static final yq1 a(Intent intent) {
        k61.e(intent, "intent");
        return new yq1(intent.getData(), intent.getAction(), intent.getType());
    }
}
