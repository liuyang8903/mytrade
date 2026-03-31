package defpackage;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class nu0 extends hd3 {
    private final String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu0(Fragment fragment, String str) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        k61.e(fragment, "fragment");
        k61.e(str, "previousFragmentId");
        this.n = str;
    }
}
