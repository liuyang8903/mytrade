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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kg extends b {
    protected View G0;

    protected View F2(int i) {
        return this.G0.findViewById(i);
    }

    protected BottomSheetBehavior G2() {
        Dialog q2 = q2();
        if (q2 instanceof a) {
            return ((a) q2).r();
        }
        return null;
    }

    protected abstract int H2();

    public abstract String I2();

    protected void J2(View view) {
        view.setVisibility(8);
    }

    protected void K2(View... viewArr) {
        for (View view : viewArr) {
            J2(view);
        }
    }

    protected abstract void L2();

    protected void M2() {
        BottomSheetBehavior G2 = G2();
        if (G2 != null) {
            G2.c1(3);
        }
    }

    protected void N2() {
        BottomSheetBehavior G2 = G2();
        if (G2 != null) {
            G2.b1(true);
        }
    }

    protected void O2(int i) {
        Q2(o0(i));
    }

    protected void P2(int i, String str) {
        Q2(p0(i, str));
    }

    protected void Q2(String str) {
        try {
            Toast.makeText(H(), str, 1).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void R2(View view) {
        view.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.G0 = layoutInflater.inflate(H2(), viewGroup, false);
        L2();
        return this.G0;
    }

    public void S2(View view, boolean z) {
        if (z) {
            R2(view);
        } else {
            J2(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        M2();
        N2();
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
