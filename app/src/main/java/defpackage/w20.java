package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.f;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.indicators.view.ColorsPallet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class w20 extends f {
    private ColorsPallet.a F0;
    private int G0 = 0;

    public void B2(int i) {
        ColorsPallet colorsPallet;
        this.G0 = i;
        if (s0() == null || (colorsPallet = (ColorsPallet) s0().findViewById(R.id.colors)) == null) {
            return;
        }
        colorsPallet.setCurrentColor(i);
    }

    public void C2(ColorsPallet.a aVar) {
        ColorsPallet colorsPallet;
        this.F0 = aVar;
        if (s0() == null || (colorsPallet = (ColorsPallet) s0().findViewById(R.id.colors)) == null) {
            return;
        }
        colorsPallet.setOnColorSelectedListener(aVar);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Dialog q2 = q2();
        if (ml1.j()) {
            q2.requestWindowFeature(1);
            return layoutInflater.inflate(R.layout.fragment_color_picker_wide, viewGroup);
        }
        q2.setTitle(R.string.line_color);
        return layoutInflater.inflate(R.layout.fragment_color_picker, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        Window window;
        Dialog q2 = q2();
        if (q2 != null && (window = q2.getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        super.n1(view, bundle);
        ColorsPallet colorsPallet = (ColorsPallet) view.findViewById(R.id.colors);
        if (colorsPallet != null) {
            colorsPallet.setCurrentColor(this.G0);
            colorsPallet.setOnColorSelectedListener(this.F0);
        }
    }
}
