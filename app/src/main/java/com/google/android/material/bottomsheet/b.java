package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.z6;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class b extends z6 {
    private boolean F0;

    /* JADX INFO: Access modifiers changed from: private */
    public void D2() {
        if (this.F0) {
            super.o2();
        } else {
            super.n2();
        }
    }

    private void E2(BottomSheetBehavior bottomSheetBehavior, boolean z) {
        this.F0 = z;
        if (bottomSheetBehavior.u0() == 5) {
            D2();
            return;
        }
        if (q2() instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) q2()).t();
        }
        bottomSheetBehavior.c0(new C0074b());
        bottomSheetBehavior.Y0(5);
    }

    private boolean F2(boolean z) {
        Dialog q2 = q2();
        if (!(q2 instanceof com.google.android.material.bottomsheet.a)) {
            return false;
        }
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) q2;
        BottomSheetBehavior r = aVar.r();
        if (!r.B0() || !aVar.s()) {
            return false;
        }
        E2(r, z);
        return true;
    }

    @Override // androidx.fragment.app.f
    public void n2() {
        if (F2(false)) {
            return;
        }
        super.n2();
    }

    @Override // androidx.fragment.app.f
    public void o2() {
        if (F2(true)) {
            return;
        }
        super.o2();
    }

    @Override // defpackage.z6, androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        return new com.google.android.material.bottomsheet.a(N(), r2());
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    private class C0074b extends BottomSheetBehavior.g {
        private C0074b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(View view, int i) {
            if (i == 5) {
                b.this.D2();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, float f) {
        }
    }
}
