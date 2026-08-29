import SwiftUI
import ComposeApp

@main
struct iOSApp: App {
    init() {
        DetailScreen_iosKt.detailSwiftUIFactory = { viewModel, navigator in
            return UIHostingController(
                rootView: DetailView(
                    viewModel: viewModel,
                    onBack: { navigator.back() }
                )
            )
        }
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
