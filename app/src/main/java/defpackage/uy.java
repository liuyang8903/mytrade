package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class uy extends FrameLayout {
    private ImageView m;
    private TextView n;
    private final d2 o;

    public uy(Context context, d2 d2Var) {
        super(context);
        this.o = d2Var;
        setupUi(context);
    }

    private void setupUi(Context context) {
        View.inflate(context, p12.V, this);
        this.m = (ImageView) findViewById(c12.D1);
        this.n = (TextView) findViewById(c12.m4);
        if (this.m != null && !isInEditMode()) {
            this.m.setImageDrawable(mm.a(context, this.o, null));
        }
        setClickable(true);
    }

    public void setUser(ChatUser chatUser) {
        if (chatUser == null) {
            return;
        }
        setTag(chatUser);
        Context context = getContext();
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setImageDrawable(mm.b(context, this.o, chatUser));
        }
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(ty.b(chatUser));
        }
    }
}
