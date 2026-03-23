package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import com.google.android.material.bottomsheet.b;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cg extends b {
    protected View G0;

    protected View G2(int i) {
        return this.G0.findViewById(i);
    }

    protected BottomSheetBehavior H2() {
        Dialog q2 = q2();
        if (q2 instanceof a) {
            return ((a) q2).r();
        }
        return null;
    }

    protected abstract int I2();

    public abstract String J2();

    protected void K2(View view) {
        view.setVisibility(8);
    }

    protected void L2(View... viewArr) {
        for (View view : viewArr) {
            K2(view);
        }
    }

    protected abstract void M2();

    protected void N2() {
        BottomSheetBehavior H2 = H2();
        if (H2 != null) {
            H2.Y0(3);
        }
    }

    protected void O2() {
        BottomSheetBehavior H2 = H2();
        if (H2 != null) {
            H2.X0(true);
        }
    }

    protected void P2(int i) {
        R2(o0(i));
    }

    protected void Q2(int i, String str) {
        R2(p0(i, str));
    }

    protected void R2(String str) {
        try {
            Toast.makeText(H(), str, 1).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.G0 = layoutInflater.inflate(I2(), viewGroup, false);
        M2();
        return this.G0;
    }

    protected void S2(View view) {
        view.setVisibility(0);
    }

    public void T2(View view, boolean z) {
        if (z) {
            S2(view);
        } else {
            K2(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        N2();
        O2();
    }

    @Override // androidx.fragment.app.f
    public int r2() {
        return c22.f;
    }

    @Override // com.google.android.material.bottomsheet.b, defpackage.z6, androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        Dialog s2 = super.s2(bundle);
        Window window = s2.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return s2;
    }
}
