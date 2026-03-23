package defpackage;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pq0 extends mz2 {
    private final String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq0(Fragment fragment, String str) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        v11.e(fragment, "fragment");
        v11.e(str, "previousFragmentId");
        this.n = str;
    }
}
