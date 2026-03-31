package defpackage;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ml3 extends hd3 {
    private final Fragment n;
    private final int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml3(Fragment fragment, Fragment fragment2, int i) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + fragment2 + " via container with ID " + i + " without using parent's childFragmentManager");
        k61.e(fragment, "fragment");
        k61.e(fragment2, "expectedParentFragment");
        this.n = fragment2;
        this.o = i;
    }
}
