package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.text.format.DateUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Locale;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatDialogStateView;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.LastMessage;
import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.PushDialogItem;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fr extends FrameLayout implements ty1 {
    private ChatDialog m;
    private PushDialogItem n;
    private TextView o;
    private ImageView p;
    private ImageView q;
    private TextView r;
    private ChatDialogStateView s;
    private TextView t;
    private View u;
    private boolean v;
    private final ty1 w;
    private final d2 x;
    private final NotificationsBase y;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ty1 {
        a() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            if (fr.this.m != null) {
                ChatDialog J = fr.this.x.J(fr.this.m.id);
                if (J != null) {
                    fr.this.m = J;
                }
                fr frVar = fr.this;
                frVar.setData(frVar.m);
            }
            if (fr.this.n != null) {
                fr frVar2 = fr.this;
                frVar2.setData(frVar2.y.getGroup(fr.this.n.getGroup()));
            }
        }
    }

    public fr(Context context, d2 d2Var, NotificationsBase notificationsBase) {
        super(context);
        this.m = null;
        this.n = null;
        this.v = true;
        this.w = new a();
        this.x = d2Var;
        this.y = notificationsBase;
        setupUi(context);
    }

    private void g(TextView textView, long j) {
        Context context = getContext();
        if (textView == null || context == null) {
            return;
        }
        if (j == 0) {
            textView.setText((CharSequence) null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (System.currentTimeMillis() - j <= 14400000) {
            sb.append(DateUtils.formatDateTime(context, j, 1));
        } else {
            sb.append(new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Long.valueOf(j)));
        }
        textView.setText(sb.toString());
    }

    private void setupUi(Context context) {
        View.inflate(context, p12.P, this);
        this.o = (TextView) findViewById(c12.F2);
        this.p = (ImageView) findViewById(c12.D1);
        this.q = (ImageView) findViewById(c12.H1);
        this.r = (TextView) findViewById(c12.R1);
        this.s = (ChatDialogStateView) findViewById(c12.l2);
        this.t = (TextView) findViewById(c12.i4);
        this.u = findViewById(c12.L3);
        setBackgroundDrawable(new q52(-7829368));
    }

    @Override // defpackage.ty1
    public void a(int i, int i2, Object obj) {
        ChatDialog chatDialog;
        if (i == 1 && (obj instanceof Long) && (chatDialog = this.m) != null && chatDialog.id == ((Long) obj).longValue()) {
            setData(this.m);
        }
    }

    public void h(boolean z) {
        View view = this.u;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Publisher.subscribe(1020, this);
        Publisher.subscribe(1008, this.w);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Publisher.unsubscribe(1008, this.w);
        Publisher.unsubscribe(1020, this);
        super.onDetachedFromWindow();
    }

    public void setData(PushDialogItem pushDialogItem) {
        if (pushDialogItem == null) {
            return;
        }
        this.n = pushDialogItem;
        this.m = null;
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(pushDialogItem.getTitle());
        }
        if (this.r != null) {
            LastMessage lastMessage = pushDialogItem.getLastMessage();
            if (lastMessage != null) {
                this.r.setText(lastMessage.getText());
            } else {
                this.r.setText((CharSequence) null);
            }
        }
        if (this.p != null) {
            int a2 = cz1.a(pushDialogItem.getCategory());
            this.p.setImageResource(a2);
            try {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) u42.e(this.p.getResources(), a2, null);
                if (bitmapDrawable != null) {
                    fb fbVar = new fb(getContext(), bitmapDrawable.getBitmap());
                    fbVar.b();
                    this.p.setImageDrawable(fbVar);
                }
            } catch (Throwable unused) {
            }
        }
        LastMessage lastMessage2 = pushDialogItem.getLastMessage();
        if (lastMessage2 != null) {
            g(this.t, lastMessage2.getTs());
        }
        if (this.s != null) {
            this.s.setVisibility(this.v && this.y.getUnreadCount(pushDialogItem.getGroup()) > 0 ? 0 : 8);
        }
        if (this.s != null) {
            this.s.b(this.y.getUnreadCount(pushDialogItem.getGroup()), this.v);
        }
    }

    public void setSubtitle(String str) {
        TextView textView = this.r;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setUnreadMarkEnable(boolean z) {
        this.v = z;
    }

    public void setData(ChatDialog chatDialog) {
        if (chatDialog == null) {
            return;
        }
        this.n = null;
        this.m = chatDialog;
        Resources resources = getResources();
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(jd0.a(chatDialog));
            if (resources != null) {
                if (chatDialog.isMuted()) {
                    this.q.setVisibility(0);
                } else {
                    this.q.setVisibility(8);
                }
            }
        }
        if (this.r != null) {
            ChatMessage N0 = this.x.N0(chatDialog.id, 0);
            String e = jd0.e(chatDialog, resources);
            if (chatDialog.type == 2) {
                long j = chatDialog.titleUser;
                if (j != 0) {
                    ChatUser l1 = this.x.l1(j);
                    if (l1 != null && e != null) {
                        if (chatDialog.titleType == 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) ty.b(l1)).append((CharSequence) ": ");
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(resources.getColor(j02.t)), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) e);
                            this.r.setText(spannableStringBuilder);
                        } else if (N0 != null) {
                            this.r.setText(new ie1().a(resources, N0, chatDialog, l1));
                        }
                    } else {
                        this.r.setText(e);
                    }
                }
            }
            this.r.setText(e);
        }
        if (this.p != null) {
            fb a2 = mm.a(getContext(), this.x, chatDialog);
            this.p.setImageDrawable(a2);
            if (chatDialog.type != 1) {
                a2.c();
            }
        }
        g(this.t, chatDialog.time);
        ChatDialogStateView chatDialogStateView = this.s;
        if (chatDialogStateView != null) {
            chatDialogStateView.c(chatDialog, this.x.D(), this.v);
        }
    }
}
