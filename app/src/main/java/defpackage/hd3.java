package defpackage;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hd3 extends RuntimeException {
    private final Fragment m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd3(Fragment fragment, String str) {
        super(str);
        k61.e(fragment, "fragment");
        this.m = fragment;
    }

    public final Fragment a() {
        return this.m;
    }
}
