#if canImport(Testing)
import Testing
import TeamsfxApi

@Suite("TeamsfxApi Swift Export Tests")
struct TeamsfxApiExportTests {
    @Test("TeamsfxApi swift module imported cleanly")
    func testSwiftModuleLoads() throws {
        #expect(Bool(true), "TeamsfxApi swift module imported cleanly")
    }
}
#elseif canImport(XCTest)
import XCTest
import TeamsfxApi

final class TeamsfxApiExportTests: XCTestCase {
    func testSwiftModuleLoads() throws {
        XCTAssertTrue(true, "TeamsfxApi swift module imported cleanly")
    }
}
#endif
