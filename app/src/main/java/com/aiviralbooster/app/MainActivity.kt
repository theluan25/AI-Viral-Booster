
package com.aiviralbooster.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AppBg = Color(0xFF080D14)
private val AppPanel = Color(0xFF14202D)
private val AppGreen = Color(0xFF00E6A0)
private val AppBlue = Color(0xFF38CFFF)
private val AppMuted = Color(0xFF9AAABA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ViralBoosterApp() }
    }
}

@Composable
fun ViralBoosterApp() {
    var selectedTab by remember { mutableStateOf("Tổng quan") }
    var topic by remember { mutableStateOf("") }
    var audience by remember { mutableStateOf("") }
    var platform by remember { mutableStateOf("TikTok") }
    var contentResult by remember { mutableStateOf("") }
    var trendResult by remember { mutableStateOf("") }
    var campaignResult by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("100000") }
    var adApproved by remember { mutableStateOf(false) }
    var serverUrl by remember { mutableStateOf("") }

    val tabs = listOf(
        "Tổng quan", "Xu hướng", "Sáng tạo",
        "Chiến dịch", "Tăng trưởng", "Quảng cáo", "Cài đặt"
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = AppGreen,
            secondary = AppBlue,
            background = AppBg,
            surface = AppPanel
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = AppBg
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    "AI VIRAL BOOSTER",
                    color = AppGreen,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    "ULTIMATE EDITION  •  AI MARKETING",
                    color = AppBlue,
                    fontSize = 10.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "● TRUNG TÂM ĐIỀU KHIỂN",
                    color = AppMuted,
                    fontSize = 11.sp
                )
                Spacer(Modifier.height(14.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    tabs.forEach { item ->
                        FilterChip(
                            selected = selectedTab == item,
                            onClick = { selectedTab = item },
                            label = { Text(item, fontSize = 12.sp) }
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    when (selectedTab) {
                        "Tổng quan" -> Dashboard(serverUrl.isNotBlank())
                        "Xu hướng" -> TrendScreen(
                            topic,
                            { topic = it },
                            trendResult,
                            { trendResult = it }
                        )
                        "Sáng tạo" -> ContentScreen(
                            topic,
                            { topic = it },
                            audience,
                            { audience = it },
                            platform,
                            { platform = it },
                            contentResult,
                            { contentResult = it }
                        )
                        "Chiến dịch" -> CampaignScreen(
                            topic,
                            { topic = it },
                            platform,
                            { platform = it },
                            campaignResult,
                            { campaignResult = it }
                        )
                        "Tăng trưởng" -> GrowthScreen()
                        "Quảng cáo" -> AdsScreen(
                            platform,
                            { platform = it },
                            budget,
                            { budget = it },
                            adApproved,
                            { adApproved = it }
                        )
                        "Cài đặt" -> SettingsScreen(
                            serverUrl,
                            { serverUrl = it }
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))
                Text(
                    "AI VIRAL BOOSTER • YOUR MARKETING COMMAND CENTER",
                    color = AppGreen,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun Heading(title: String, subtitle: String) {
    Text(
        title,
        color = AppGreen,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )
    Spacer(Modifier.height(4.dp))
    Text(subtitle, color = AppMuted, fontSize = 12.sp)
    Spacer(Modifier.height(14.dp))
}

@Composable
fun PanelCard(title: String, body: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppPanel
        ),
        shape = RoundedCornerShape(15.dp)
    ) {
        Column(Modifier.padding(15.dp)) {
            Text(
                title,
                color = AppBlue,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Spacer(Modifier.height(7.dp))
            Text(
                body,
                color = Color.White,
                fontSize = 13.sp,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun Dashboard(serverConnected: Boolean) {
    Heading(
        "TRUNG TÂM ĐIỀU KHIỂN",
        "Quản lý hoạt động marketing Facebook và TikTok"
    )

    PanelCard(
        "TRẠNG THÁI AI",
        if (serverConnected)
            "Đã lưu địa chỉ máy chủ. Chưa xác minh kết nối AI."
        else
            "Chưa cấu hình máy chủ AI trực tuyến."
    )

    PanelCard(
        "ĐỘI NGŨ 6 TRỢ LÝ AI",
        "01 • TREND RADAR\nPhát hiện và tổng hợp xu hướng.\n\n" +
        "02 • CONTENT STUDIO\nSáng tạo nội dung và ý tưởng video.\n\n" +
        "03 • CAMPAIGN MASTER\nLập kế hoạch chiến dịch marketing.\n\n" +
        "04 • GROWTH ANALYST\nPhân tích hiệu quả và đề xuất tăng trưởng.\n\n" +
        "05 • ADS COMMANDER\nLập đề xuất ngân sách quảng cáo.\n\n" +
        "06 • APPROVAL GATE\nKiểm soát và chờ bạn phê duyệt."
    )

    PanelCard(
        "NỀN TẢNG HỖ TRỢ",
        "Facebook • TikTok\n\n" +
        "Kết nối tài khoản chính thức cần được cấp quyền riêng."
    )

    PanelCard(
        "NGUYÊN TẮC AN TOÀN",
        "AI đề xuất → Bạn kiểm tra → Bạn phê duyệt.\n\n" +
        "Không tự ý đăng bài, chạy quảng cáo hoặc thay đổi ngân sách."
    )
}

@Composable
fun TrendScreen(
    topic: String,
    onTopic: (String) -> Unit,
    result: String,
    onResult: (String) -> Unit
) {
    Heading(
        "TREND RADAR",
        "Trợ lý nghiên cứu chủ đề và xu hướng"
    )

    OutlinedTextField(
        value = topic,
        onValueChange = onTopic,
        label = { Text("Chủ đề muốn nghiên cứu") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(12.dp))

    Button(
        onClick = {
            onResult(
                if (topic.isBlank()) {
                    "Hãy nhập chủ đề trước."
                } else {
                    "YÊU CẦU NGHIÊN CỨU\n\n" +
                    "Chủ đề: $topic\n\n" +
                    "Các nội dung cần phân tích:\n" +
                    "• Từ khóa và chủ đề liên quan.\n" +
                    "• Nhóm khán giả tiềm năng.\n" +
                    "• Cơ hội sáng tạo nội dung.\n" +
                    "• Ý tưởng thử nghiệm chiến dịch.\n\n" +
                    "Đây là khung phân tích mẫu. " +
                    "Cần kết nối AI trực tuyến để có kết quả nghiên cứu thực tế."
                }
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("PHÂN TÍCH CHỦ ĐỀ")
    }

    if (result.isNotBlank()) {
        Spacer(Modifier.height(12.dp))
        PanelCard("KẾT QUẢ", result)
    }

    PanelCard(
        "NHIỆM VỤ CỦA TREND RADAR",
        "• Theo dõi từ khóa và chủ đề.\n" +
        "• Phân loại xu hướng theo lĩnh vực.\n" +
        "• Tìm cơ hội nội dung.\n" +
        "• Đề xuất hướng thử nghiệm.\n\n" +
        "Dữ liệu xu hướng trực tiếp cần máy chủ và nguồn dữ liệu phù hợp."
    )
}

@Composable
fun PlatformPicker(
    platform: String,
    onPlatform: (String) -> Unit
) {
    Text("NỀN TẢNG", color = Color.White, fontWeight = FontWeight.Bold)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("TikTok", "Facebook", "Cả hai").forEach { item ->
            FilterChip(
                selected = platform == item,
                onClick = { onPlatform(item) },
                label = { Text(item) }
            )
        }
    }
}

@Composable
fun ContentScreen(
    topic: String,
    onTopic: (String) -> Unit,
    audience: String,
    onAudience: (String) -> Unit,
    platform: String,
    onPlatform: (String) -> Unit,
    result: String,
    onResult: (String) -> Unit
) {
    Heading(
        "CONTENT STUDIO",
        "Trợ lý xây dựng nội dung marketing"
    )

    PlatformPicker(platform, onPlatform)
    Spacer(Modifier.height(10.dp))

    OutlinedTextField(
        value = topic,
        onValueChange = onTopic,
        label = { Text("Sản phẩm hoặc chủ đề") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(10.dp))

    OutlinedTextField(
        value = audience,
        onValueChange = onAudience,
        label = { Text("Khách hàng mục tiêu") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(12.dp))

    Button(
        onClick = {
            onResult(
                if (topic.isBlank()) {
                    "Hãy nhập sản phẩm hoặc chủ đề."
                } else {
                    "BẢN YÊU CẦU SÁNG TẠO\n\n" +
                    "Nền tảng: $platform\n" +
                    "Chủ đề: $topic\n" +
                    "Khách hàng: ${audience.ifBlank { "Chưa xác định" }}\n\n" +
                    "CẤU TRÚC NỘI DUNG ĐỀ XUẤT\n" +
                    "1. Mở đầu bằng câu hỏi hoặc vấn đề thu hút.\n" +
                    "2. Nêu lợi ích chính.\n" +
                    "3. Đưa ví dụ hoặc minh chứng.\n" +
                    "4. Kết thúc bằng lời kêu gọi hành động.\n\n" +
                    "Đây là khung gợi ý mẫu, chưa phải kết quả AI trực tuyến."
                }
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("TẠO Ý TƯỞNG NỘI DUNG")
    }

    if (result.isNotBlank()) {
        Spacer(Modifier.height(12.dp))
        PanelCard("BẢN NHÁP NỘI DUNG", result)
    }

    PanelCard(
        "CÔNG CỤ SÁNG TẠO",
        "• Ý tưởng video ngắn.\n" +
        "• Tiêu đề và nội dung bài đăng.\n" +
        "• Kịch bản video.\n" +
        "• Hashtag và lời kêu gọi hành động.\n" +
        "• Biến thể nội dung cho từng nền tảng."
    )
}

@Composable
fun CampaignScreen(
    topic: String,
    onTopic: (String) -> Unit,
    platform: String,
    onPlatform: (String) -> Unit,
    result: String,
    onResult: (String) -> Unit
) {
    Heading(
        "CAMPAIGN MASTER",
        "Lập kế hoạch chiến dịch marketing"
    )

    PlatformPicker(platform, onPlatform)
    Spacer(Modifier.height(10.dp))

    OutlinedTextField(
        value = topic,
        onValueChange = onTopic,
        label = { Text("Mục tiêu chiến dịch") },
        modifier = Modifier.fillMaxWidth(),
        minLines = 2
    )

    Spacer(Modifier.height(12.dp))

    Button(
        onClick = {
            onResult(
                if (topic.isBlank()) {
                    "Hãy nhập mục tiêu chiến dịch."
                } else {
                    "KẾ HOẠCH CHIẾN DỊCH NHÁP\n\n" +
                    "Mục tiêu: $topic\n" +
                    "Nền tảng: $platform\n\n" +
                    "GIAI ĐOẠN 1 – CHUẨN BỊ\n" +
                    "Xác định khách hàng, thông điệp và nội dung.\n\n" +
                    "GIAI ĐOẠN 2 – TRIỂN KHAI\n" +
                    "Thử nghiệm các nội dung và theo dõi phản hồi.\n\n" +
                    "GIAI ĐOẠN 3 – TỐI ƯU\n" +
                    "Đánh giá dữ liệu và đề xuất điều chỉnh.\n\n" +
                    "Đây là kế hoạch mẫu, chưa được thực thi."
                }
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("LẬP KẾ HOẠCH")
    }

    if (result.isNotBlank()) {
        Spacer(Modifier.height(12.dp))
        PanelCard("KẾ HOẠCH ĐỀ XUẤT", result)
    }

    PanelCard(
        "QUY TRÌNH KIỂM SOÁT",
        "Mọi chiến dịch phải được bạn xem xét và phê duyệt trước khi triển khai."
    )
}

@Composable
fun GrowthScreen() {
    Heading(
        "GROWTH ANALYST",
        "Phân tích và tối ưu tăng trưởng"
    )

    PanelCard(
        "CÁC CHỈ SỐ CẦN THEO DÕI",
        "• Lượt tiếp cận.\n" +
        "• Lượt xem và thời gian xem.\n" +
        "• Tỷ lệ tương tác.\n" +
        "• Lượt nhấp và chuyển đổi.\n" +
        "• Chi phí trên mỗi kết quả."
    )

    PanelCard(
        "PHƯƠNG PHÁP TỐI ƯU",
        "1. Xác định mục tiêu đo lường.\n" +
        "2. Thu thập dữ liệu từ tài khoản được cấp quyền.\n" +
        "3. So sánh hiệu quả nội dung.\n" +
        "4. Đề xuất phương án cải thiện.\n" +
        "5. Chờ người dùng phê duyệt."
    )

    PanelCard(
        "TRẠNG THÁI DỮ LIỆU",
        "Chưa kết nối tài khoản nên chưa có số liệu thực tế. " +
        "Ứng dụng không tự tạo lượt xem hoặc kết quả giả."
    )
}

@Composable
fun AdsScreen(
    platform: String,
    onPlatform: (String) -> Unit,
    budget: String,
    onBudget: (String) -> Unit,
    approved: Boolean,
    onApproved: (Boolean) -> Unit
) {
    Heading(
        "ADS COMMANDER",
        "Đề xuất ngân sách và kiểm soát quảng cáo"
    )

    PlatformPicker(platform) {
        onPlatform(it)
        onApproved(false)
    }

    Spacer(Modifier.height(12.dp))

    OutlinedTextField(
        value = budget,
        onValueChange = {
            onBudget(it.filter { char -> char.isDigit() })
            onApproved(false)
        },
        label = { Text("Ngân sách dự kiến mỗi ngày (VNĐ)") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(12.dp))

    Button(
        onClick = { onApproved(true) },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("DUYỆT BẢN ĐỀ XUẤT")
    }

    if (approved) {
        Spacer(Modifier.height(12.dp))
        PanelCard(
            "ĐÃ DUYỆT BẢN NHÁP",
            "Nền tảng: $platform\n" +
            "Ngân sách dự kiến: ${budget.ifBlank { "0" }} VNĐ/ngày\n\n" +
            "Đây chỉ là xác nhận bản đề xuất trong ứng dụng. " +
            "Chưa có quảng cáo nào được tạo hoặc thanh toán."
        )
    }

    PanelCard(
        "KIỂM SOÁT NGÂN SÁCH",
        "• Xác định mục tiêu quảng cáo.\n" +
        "• Đề xuất ngân sách thử nghiệm.\n" +
        "• Theo dõi chi phí và hiệu quả.\n" +
        "• Chỉ triển khai khi có xác nhận riêng."
    )
}

@Composable
fun SettingsScreen(
    serverUrl: String,
    onServerUrl: (String) -> Unit
) {
    Heading(
        "CÀI ĐẶT HỆ THỐNG",
        "Cấu hình kết nối máy chủ AI"
    )

    PanelCard(
        "MÁY CHỦ AI",
        "Địa chỉ Cloudflare Worker sẽ được cấu hình tại đây. " +
        "Chỉ nhập địa chỉ máy chủ HTTPS do bạn quản lý."
    )

    OutlinedTextField(
        value = serverUrl,
        onValueChange = onServerUrl,
        label = { Text("Địa chỉ máy chủ HTTPS") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )

    Spacer(Modifier.height(12.dp))

    PanelCard(
        "NHÀ CUNG CẤP AI DỰ KIẾN",
        "• OpenAI\n• Google Gemini\n\n" +
        "Khóa API cần lưu an toàn trên máy chủ, không nhúng trực tiếp vào ứng dụng."
    )

    PanelCard(
        "KẾT NỐI NỀN TẢNG",
        "Facebook và TikTok cần quy trình cấp quyền chính thức. " +
        "Không nhập mật khẩu tài khoản vào ứng dụng."
    )

    PanelCard(
        "LƯU Ý",
        "Việc nhập địa chỉ máy chủ hiện chỉ lưu trong phiên sử dụng. " +
        "Chức năng kiểm tra và kết nối máy chủ sẽ được triển khai ở bước tiếp theo."
    )
}
