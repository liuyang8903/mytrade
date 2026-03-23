package defpackage;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mz2 extends RuntimeException {
    private final Fragment m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz2(Fragment fragment, String str) {
        super(str);
        v11.e(fragment, "fragment");
        this.m = fragment;
    }

    public final Fragment a() {
        return this.m;
    }
}
