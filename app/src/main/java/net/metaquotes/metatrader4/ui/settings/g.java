package net.metaquotes.metatrader4.ui.settings;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import defpackage.zh1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.settings.e;
import net.metaquotes.metatrader4.ui.settings.g;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class g implements e {
    private final Context a;

    g(Context context) {
        this.a = context;
    }

    public static /* synthetic */ void c(e.a aVar, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = -1;
            }
        }
        Settings.o("UI.Theme", i2);
        androidx.appcompat.app.b.L(i2);
        if (aVar != null) {
            aVar.a();
        }
    }

    private String d(Resources resources) {
        int o = androidx.appcompat.app.b.o();
        return o != 1 ? o != 2 ? resources.getString(R.string.settings_theme_system) : resources.getString(R.string.theme_dark) : resources.getString(R.string.theme_light);
    }

    public static void e() {
        androidx.appcompat.app.b.L(Settings.c("UI.Theme", -1));
    }

    @Override // net.metaquotes.metatrader4.ui.settings.e
    public void a(final e.a aVar) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: a13
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                g.c(e.a.this, dialogInterface, i);
            }
        };
        int c = Settings.c("UI.Theme", -1);
        int i = 1;
        if (c != 1) {
            i = 2;
            if (c != 2) {
                i = 0;
            }
        }
        new zh1(this.a).R(R.string.settings_choose_theme).Q(new String[]{this.a.getString(R.string.settings_theme_system), this.a.getString(R.string.settings_theme_light), this.a.getString(R.string.settings_theme_dark)}, i, onClickListener).I(R.string.cancel, null).w();
    }

    @Override // net.metaquotes.metatrader4.ui.settings.e
    public View b(f fVar, View view, ViewGroup viewGroup) {
        View inflate = ((LayoutInflater) this.a.getSystemService("layout_inflater")).inflate(R.layout.record_settings_checkbox, viewGroup, false);
        TextView textView = (TextView) inflate.findViewById(R.id.title);
        TextView textView2 = (TextView) inflate.findViewById(R.id.hint);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.check);
        if (textView != null) {
            textView.setText(fVar.c());
        }
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        String d = d(this.a.getResources());
        if (d != null && textView2 != null) {
            textView2.setText(d);
        }
        return inflate;
    }
}
