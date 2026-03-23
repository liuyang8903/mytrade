package defpackage;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i53 extends mz2 {
    private final Fragment n;
    private final int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i53(Fragment fragment, Fragment fragment2, int i) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + fragment2 + " via container with ID " + i + " without using parent's childFragmentManager");
        v11.e(fragment, "fragment");
        v11.e(fragment2, "expectedParentFragment");
        this.n = fragment2;
        this.o = i;
    }
}
