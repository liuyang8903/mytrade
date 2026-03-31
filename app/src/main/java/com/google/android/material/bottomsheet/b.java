package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.z6;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class b extends z6 {
    private boolean F0;

    /* JADX INFO: Access modifiers changed from: private */
    public void C2() {
        if (this.F0) {
            super.o2();
        } else {
            super.n2();
        }
    }

    private void D2(BottomSheetBehavior bottomSheetBehavior, boolean z) {
        this.F0 = z;
        if (bottomSheetBehavior.u0() == 5) {
            C2();
            return;
        }
        if (q2() instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) q2()).v();
        }
        bottomSheetBehavior.c0(new C0067b());
        bottomSheetBehavior.c1(5);
    }

    private boolean E2(boolean z) {
        Dialog q2 = q2();
        if (!(q2 instanceof com.google.android.material.bottomsheet.a)) {
            return false;
        }
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) q2;
        BottomSheetBehavior r = aVar.r();
        if (!r.B0() || !aVar.s()) {
            return false;
        }
        D2(r, z);
        return true;
    }

    @Override // androidx.fragment.app.f
    public void n2() {
        if (E2(false)) {
            return;
        }
        super.n2();
    }

    @Override // androidx.fragment.app.f
    public void o2() {
        if (E2(true)) {
            return;
        }
        super.o2();
    }

    @Override // defpackage.z6, androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        return new com.google.android.material.bottomsheet.a(N(), r2());
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    private class C0067b extends BottomSheetBehavior.g {
        private C0067b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(View view, int i) {
            if (i == 5) {
                b.this.C2();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, float f) {
        }
    }
}
