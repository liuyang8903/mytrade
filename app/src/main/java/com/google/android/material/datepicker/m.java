package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import defpackage.wq1;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class m extends Fragment {
    protected final LinkedHashSet p0 = new LinkedHashSet();

    m() {
    }

    boolean k2(wq1 wq1Var) {
        return this.p0.add(wq1Var);
    }

    void l2() {
        this.p0.clear();
    }
}
