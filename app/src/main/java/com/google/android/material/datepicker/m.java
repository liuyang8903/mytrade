package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import defpackage.xy1;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class m extends Fragment {
    protected final LinkedHashSet p0 = new LinkedHashSet();

    m() {
    }

    boolean k2(xy1 xy1Var) {
        return this.p0.add(xy1Var);
    }

    void l2() {
        this.p0.clear();
    }
}
